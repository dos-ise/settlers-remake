/*******************************************************************************
 * Copyright (c) 2026
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"),
 * to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense,
 * and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER
 * DEALINGS IN THE SOFTWARE.
 *******************************************************************************/
package jsettlers.logic.campaign;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;

import org.junit.Assume;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import jsettlers.common.campaign.CampaignMission;
import jsettlers.common.campaign.ECampaign;
import jsettlers.logic.map.loading.MapLoadException;
import jsettlers.logic.map.loading.MapLoader;

/**
 * Tests the campaign map resolution logic.
 *
 * @author Copilot
 */
public class CampaignMapProviderTest {

	@Rule
	public TemporaryFolder temporaryFolder = new TemporaryFolder();

	private File settlersFolder;

	@Before
	public void setUp() throws IOException {
		settlersFolder = temporaryFolder.newFolder("settlers");
	}

	@Test
	public void testMissionValidation() {
		CampaignMission first = new CampaignMission(ECampaign.ROMAN, 1, true);
		assertEquals("R1", first.getMapName());
		assertEquals("R1.MAP", first.getMapFileName());
		assertTrue(first.isUnlocked());

		CampaignMission locked = new CampaignMission(ECampaign.ROMAN, 3, false);
		assertFalse(locked.isUnlocked());
	}

	@Test(expected = IllegalArgumentException.class)
	public void testMissionNumberTooLow() {
		new CampaignMission(ECampaign.ROMAN, 0, true);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testMissionNumberTooHigh() {
		new CampaignMission(ECampaign.ROMAN, ECampaign.MISSION_COUNT + 1, true);
	}

	@Test
	public void testFindMapFilePrefersBaseGameLocation() throws IOException {
		File baseMap = new File(settlersFolder, "S3" + File.separator + "MIS_M" + File.separator + "R" + File.separator + "R1.MAP");
		baseMap.getParentFile().mkdirs();
		baseMap.createNewFile();
		File missionCdMap = new File(settlersFolder, "S3MCD" + File.separator + "MAP" + File.separator + "MIS_M" + File.separator + "R" + File.separator + "R1.MAP");
		missionCdMap.getParentFile().mkdirs();
		missionCdMap.createNewFile();

		CampaignMapProvider provider = new CampaignMapProvider(settlersFolder);
		assertEquals(baseMap, provider.findMapFile(new CampaignMission(ECampaign.ROMAN, 1, true)));
	}

	@Test
	public void testFindMapFileFallsBackToMissionCd() throws IOException {
		File missionCdMap = new File(settlersFolder, "S3MCD" + File.separator + "MAP" + File.separator + "MIS_M" + File.separator + "R" + File.separator + "R2.MAP");
		missionCdMap.getParentFile().mkdirs();
		missionCdMap.createNewFile();

		CampaignMapProvider provider = new CampaignMapProvider(settlersFolder);
		assertEquals(missionCdMap, provider.findMapFile(new CampaignMission(ECampaign.ROMAN, 2, true)));
	}

	@Test
	public void testFindMapFileReturnsNullWhenMissing() {
		CampaignMapProvider provider = new CampaignMapProvider(settlersFolder);
		assertNull(provider.findMapFile(new CampaignMission(ECampaign.ROMAN, 8, true)));
	}

	@Test(expected = MapLoadException.class)
	public void testLoadMissionThrowsWhenMissing() throws MapLoadException {
		CampaignMapProvider provider = new CampaignMapProvider(settlersFolder);
		provider.loadMission(new CampaignMission(ECampaign.ROMAN, 8, true));
	}

	/**
	 * Loads the first Roman mission from the original Settlers 3 data folder. Skipped when the data
	 * folder is not present on the machine.
	 */
	@Test
	public void testLoadFirstRomanMissionFromRealData() throws MapLoadException {
		File data = new File("D:\\thesettlers3");
		Assume.assumeTrue("Original Settlers 3 data not present at " + data.getAbsolutePath(), data.isDirectory());

		CampaignMapProvider provider = new CampaignMapProvider(data);
		MapLoader loader = provider.loadMission(new CampaignMission(ECampaign.ROMAN, 1, true));
		assertTrue("R1 map should have at least one player", loader.getMaxPlayers() > 0);
	}
}
