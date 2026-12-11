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
package jsettlers.common.campaign;

/**
 * A single mission of a campaign. The map file is resolved relative to the original game data folder
 * by the host application (see {@code jsettlers.logic.campaign.CampaignMapProvider}).
 *
 * @author Copilot
 */
public class CampaignMission {

	private final ECampaign campaign;
	private final int missionNumber;
	private final boolean unlocked;

	public CampaignMission(ECampaign campaign, int missionNumber, boolean unlocked) {
		if(missionNumber < 1 || missionNumber > campaign.getMissionCount()) {
			throw new IllegalArgumentException("missionNumber must be between 1 and " + campaign.getMissionCount());
		}
		this.campaign = campaign;
		this.missionNumber = missionNumber;
		this.unlocked = unlocked;
	}

	public ECampaign getCampaign() {
		return campaign;
	}

	public int getMissionNumber() {
		return missionNumber;
	}

	/**
	 * @return Whether this mission is playable (i.e. has been unlocked by finishing the previous one).
	 */
	public boolean isUnlocked() {
		return unlocked;
	}

	/**
	 * @return The name of the map file for this mission, e.g. {@code "R1.MAP"}.
	 */
	public String getMapFileName() {
		return campaign.getPrefix() + missionNumber + ".MAP";
	}

	/**
	 * @return The map name as shown by the original game, e.g. {@code "R1"}.
	 */
	public String getMapName() {
		return campaign.getPrefix() + missionNumber;
	}
}
