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
package jsettlers.graphics.menu;

import go.graphics.text.EFontSize;
import jsettlers.common.Color;
import jsettlers.common.campaign.CampaignMission;
import jsettlers.graphics.localization.Labels;
import jsettlers.graphics.ui.Label;
import jsettlers.graphics.ui.UIPanel;
import jsettlers.graphics.ui.UIListItem;

/**
 * A list item that shows a single campaign mission and whether it is available or still locked.
 *
 * @author Copilot
 */
public class CampaignMissionListItem extends UIPanel implements UIListItem {
	private static final Color HIGHLIGHT_COLOR = new Color(1, 0.9f, 0.45f, 1);
	private static final Color LOCKED_COLOR = new Color(0.6f, 0.6f, 0.6f, 1);

	private final Label nameLabel;
	private final Label statusLabel;
	private final boolean locked;

	/**
	 * Creates a new list item for the given mission.
	 *
	 * @param mission
	 *            The mission to show.
	 */
	public CampaignMissionListItem(CampaignMission mission) {
		this.locked = !mission.isUnlocked();

		nameLabel = new Label(Labels.getString("campaign-mission-name", mission.getMapName()), EFontSize.NORMAL,
				Label.EHorizontalAlignment.LEFT);
		addChild(nameLabel, 0.025f, 0.55f, 0.6f, 0.95f);

		statusLabel = new Label(Labels.getString(locked ? "campaign-mission-locked" : "campaign-mission-available"),
				EFontSize.SMALL, Label.EHorizontalAlignment.RIGHT);
		statusLabel.setTextColor(locked ? LOCKED_COLOR : null);
		addChild(statusLabel, 0.6f, 0.55f, 0.975f, 0.95f);
	}

	@Override
	public void setHighlighted(boolean highlight) {
		nameLabel.setTextColor(highlight ? HIGHLIGHT_COLOR : null);
		statusLabel.setTextColor(highlight ? HIGHLIGHT_COLOR : (locked ? LOCKED_COLOR : null));
	}
}
