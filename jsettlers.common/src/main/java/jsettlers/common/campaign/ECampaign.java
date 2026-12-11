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
 * The three campaigns of the original Settlers 3 game. Each campaign consists of 8 missions.
 * <p>
 * The {@code prefix} matches the map file name prefix used by the original game (e.g. the Roman
 * missions are named {@code R1.MAP} ... {@code R8.MAP}).
 *
 * @author Copilot
 */
public enum ECampaign {
	ROMAN("R", "campaign-roman"),
	EGYPTIAN("E", "campaign-egyptian"),
	ASIAN("J", "campaign-asian");

	/** Number of missions in each campaign. */
	public static final int MISSION_COUNT = 8;

	private final String prefix;
	private final String labelKey;

	ECampaign(String prefix, String labelKey) {
		this.prefix = prefix;
		this.labelKey = labelKey;
	}

	/**
	 * @return The map file name prefix of this campaign (e.g. {@code "R"} for the Romans).
	 */
	public String getPrefix() {
		return prefix;
	}

	/**
	 * @return The label key used to look up the display name of this campaign.
	 */
	public String getLabelKey() {
		return labelKey;
	}

	/**
	 * @return The number of missions in this campaign.
	 */
	public int getMissionCount() {
		return MISSION_COUNT;
	}
}
