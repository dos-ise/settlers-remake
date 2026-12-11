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

import java.io.File;

import jsettlers.common.campaign.CampaignMission;
import jsettlers.logic.map.loading.MapLoadException;
import jsettlers.logic.map.loading.MapLoader;
import jsettlers.logic.map.loading.list.DirectoryMapLister;

/**
 * Resolves and loads the campaign maps of the original Settlers 3 game relative to the configured
 * game data folder. The original game stores the campaign missions in two locations:
 * <ul>
 * <li>{@code S3\MIS_M\<prefix>\<prefix><number>.MAP} (base game),</li>
 * <li>{@code S3MCD\MAP\MIS_M\<prefix>\<prefix><number>.MAP} (Mission CD version).</li>
 * </ul>
 * The base game location is preferred; if it is missing the Mission CD location is used as a
 * fallback.
 *
 * @author Copilot
 */
public class CampaignMapProvider {

	private static final String CAMPAIGN_DIR_BASE = "S3" + File.separator + "MIS_M";
	private static final String CAMPAIGN_DIR_MISSION_CD = "S3MCD" + File.separator + "MAP" + File.separator + "MIS_M";

	private final File settlersFolder;

	public CampaignMapProvider(File settlersFolder) {
		this.settlersFolder = settlersFolder;
	}

	/**
	 * Loads the map for the given campaign mission.
	 *
	 * @param mission
	 *            The mission to load.
	 * @return The {@link MapLoader} for the mission's map.
	 * @throws MapLoadException
	 *             If the map cannot be found or loaded.
	 */
	public MapLoader loadMission(CampaignMission mission) throws MapLoadException {
		File mapFile = findMapFile(mission);
		if(mapFile == null) {
			throw new MapLoadException("Campaign map not found: " + mission.getMapFileName()
					+ " (searched in " + settlersFolder.getAbsolutePath() + ")");
		}
		return MapLoader.getLoaderForListedMap(new DirectoryMapLister.ListedMapFile(mapFile));
	}

	/**
	 * Resolves the map file for the given mission, preferring the base game location and falling
	 * back to the Mission CD location.
	 *
	 * @param mission
	 *            The mission to resolve.
	 * @return The map file, or {@code null} if it does not exist in either location.
	 */
	public File findMapFile(CampaignMission mission) {
		String subPath = mission.getCampaign().getPrefix() + File.separator + mission.getMapFileName();

		File base = new File(settlersFolder, CAMPAIGN_DIR_BASE + File.separator + subPath);
		if(base.isFile()) {
			return base;
		}

		File missionCd = new File(settlersFolder, CAMPAIGN_DIR_MISSION_CD + File.separator + subPath);
		if(missionCd.isFile()) {
			return missionCd;
		}

		return null;
	}
}
