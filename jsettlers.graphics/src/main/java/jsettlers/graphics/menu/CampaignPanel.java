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

import java.util.List;
import java.util.function.Consumer;

import go.graphics.text.EFontSize;
import jsettlers.common.campaign.CampaignMission;
import jsettlers.common.campaign.ECampaign;
import jsettlers.graphics.action.ExecutableAction;
import jsettlers.graphics.localization.Labels;
import jsettlers.graphics.ui.Label;
import jsettlers.graphics.ui.LabeledButton;
import jsettlers.graphics.ui.UIList;
import jsettlers.graphics.ui.UIPanel;

/**
 * The shared campaign selection menu. Shows the missions of a campaign as a list and lets the player
 * start an unlocked mission.
 *
 * @author Copilot
 */
public class CampaignPanel extends UIPanel {
	private final UIList<CampaignMission> missionList;
	private final Consumer<CampaignMission> onStart;
	private final Runnable onBack;

	/**
	 * Creates a new campaign panel.
	 *
	 * @param campaign
	 *            The campaign to show.
	 * @param missions
	 *            The missions of the campaign.
	 * @param onStart
	 *            Called with the selected mission when the player starts it.
	 * @param onBack
	 *            Called when the player goes back to the main menu.
	 */
	public CampaignPanel(ECampaign campaign, List<CampaignMission> missions, Consumer<CampaignMission> onStart, Runnable onBack) {
		this.onStart = onStart;
		this.onBack = onBack;

		Label titleLabel = new Label(Labels.getString(campaign.getLabelKey()), EFontSize.HEADLINE);
		addChild(titleLabel, 0.1f, 0.9f, 0.9f, 1f);

		missionList = new UIList<>(missions, CampaignMissionListItem::new, 0.12f, MapListItem.LIST_BACKGROUND,
				MapListItem.EVEN_ROW_BACKGROUND, MapListItem.ODD_ROW_BACKGROUND, MapListItem.SELECTED_ROW_BACKGROUND);
		addChild(missionList, 0.1f, 0.15f, 0.9f, 0.88f);

		LabeledButton startButton = new LabeledButton(Labels.getString("campaign-start"), new ExecutableAction() {
			@Override
			public void execute() {
				startSelectedMission();
			}
		});
		addChild(startButton, 0.1f, 0.05f, 0.5f, 0.13f);

		LabeledButton backButton = new LabeledButton(Labels.getString("settings-back"), new ExecutableAction() {
			@Override
			public void execute() {
				onBack.run();
			}
		});
		addChild(backButton, 0.5f, 0.05f, 0.9f, 0.13f);
	}

	private void startSelectedMission() {
		CampaignMission selected = missionList.getActiveItem();
		if(selected != null && selected.isUnlocked()) {
			onStart.accept(selected);
		}
	}

	@Override
	public boolean handleKey(String keyCode) {
		if("ENTER".equals(keyCode) || "RETURN".equals(keyCode)) {
			startSelectedMission();
			return true;
		}
		return super.handleKey(keyCode);
	}
}
