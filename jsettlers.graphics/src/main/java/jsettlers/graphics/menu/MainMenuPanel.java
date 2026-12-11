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

import java.util.function.Consumer;

import go.graphics.text.EFontSize;
import jsettlers.graphics.action.ExecutableAction;
import jsettlers.graphics.localization.Labels;
import jsettlers.graphics.settings.ISettings;
import jsettlers.graphics.ui.AspectRatioImagePanel;
import jsettlers.graphics.ui.BorderPanel;
import jsettlers.graphics.ui.ImagePanel;
import jsettlers.graphics.ui.LabeledButton;
import jsettlers.graphics.ui.UIPanel;

/**
 * The shared main menu. Shows the main buttons on the left and the currently active sub menu (e.g. the map selection)
 * on the right.
 *
 * @author Copilot
 */
public class MainMenuPanel extends UIPanel {
	private final UIPanel contentPanel = new UIPanel();
	private final MainMenuActions actions;
	private final ISettings settings;

	/**
	 * Creates a new main menu.
	 *
	 * @param actions
	 *            The actions the menu triggers on the host application.
	 * @param freshMaps
	 *            Provides the maps for a new single player game.
	 * @param savedMaps
	 *            Provides the savegames to load.
	 */
	public MainMenuPanel(MainMenuActions actions, ISettings settings, MapListProvider freshMaps, MapListProvider savedMaps) {
		this.actions = actions;
		this.settings = settings;
		MenuImageProvider images = MenuImageProvider.getInstance();
		if (images != null) {
			setBackgroundImage(images.getBackground());
		}

		UIPanel buttonPanel = new UIPanel();
		addChild(buttonPanel, 0.03f, 0.1f, 0.28f, 0.9f);

		addMenuButton(buttonPanel, "main-panel-tutorial-button", 0f, 0.84f, 1f, 0.96f, actions::startTutorial);
		addMenuButton(buttonPanel, "main-panel-campaign-button", 0f, 0.7f, 1f, 0.82f,
				() -> actions.showCampaign(this::setContent, this::showMainContent));
		addMenuButton(buttonPanel, "main-panel-new-single-player-game-button", 0f, 0.56f, 1f, 0.68f,
				() -> showOpenPanel(Labels.getString("start-newgame"), freshMaps, Labels.getString("start-newgame-start"), actions::startNewSinglePlayerGame, null));
		addMenuButton(buttonPanel, "start-loadgame", 0f, 0.42f, 1f, 0.54f,
				() -> showOpenPanel(Labels.getString("start-loadgame"), savedMaps, Labels.getString("start-loadgame-start"), actions::startLoadGame, actions::deleteSavegame));
		addMenuButton(buttonPanel, "start-multiplayer", 0f, 0.28f, 1f, 0.4f,
				() -> actions.showMultiplayerGame(this::setContent, this::showMainContent));
		addMenuButton(buttonPanel, "settings-title", 0f, 0.14f, 1f, 0.26f, this::showSettings);
		addMenuButton(buttonPanel, "main-panel-exit-button", 0f, 0f, 1f, 0.12f, actions::exit);

		addChild(contentPanel, 0.32f, 0.1f, 0.97f, 0.9f);

		if (images != null) {
			// gold-yellow frame, drawn in front of the stones but behind the leaves like in the old desktop menu
			addChild(new BorderPanel(images.getBorder(), 0.3f), 0, 0, 1, 1);
		}

		showMainContent();

		if (images != null) {
			// decorative leaves, drawn on top like in the desktop menu
			addChild(new ImagePanel(images.getLeavesRight()), 0.8f, 0.79f, 1f, 1f);
			addChild(new ImagePanel(images.getLeavesLeft()), 0f, 0.843f, 0.115f, 1f);
		}
	}

	private void addMenuButton(UIPanel panel, String labelKey, float left, float bottom, float right, float top, Runnable action) {
		LabeledButton button = new LabeledButton(Labels.getString(labelKey), new ExecutableAction() {
			@Override
			public void execute() {
				action.run();
			}
		}, EFontSize.HEADLINE, MenuColors.TEXT_COLOR);
		panel.addChild(button, left, bottom, right, top);
	}

	private void showOpenPanel(String title, MapListProvider provider, String openButtonText, Consumer<MapMenuItem> onSelect,
			Consumer<MapMenuItem> onDelete) {
		setContent(new OpenPanel(title, provider, openButtonText, onSelect, this::showMainContent, onDelete));
	}

	/**
	 * Sets the content of the right hand side of the menu.
	 *
	 * @param panel
	 *            The panel to show.
	 */
	public void setContent(UIPanel panel) {
		contentPanel.removeAll();
		contentPanel.addChild(panel, 0, 0, 1, 1);
	}

	/**
	 * Shows the settings in the right hand side of the menu frame.
	 */
	public void showSettings() {
		SettingsMenuPanel settingsPanel = new SettingsMenuPanel(settings, this::showMainContent);
		settingsPanel.initializeValues();
		setContent(settingsPanel);
	}

	/**
	 * Shows the main menu content (clears the right hand side).
	 */
	public void showMainContent() {
		contentPanel.removeAll();
		MenuImageProvider images = MenuImageProvider.getInstance();
		if (images != null && images.getIcon() != null) {
			contentPanel.addChild(new AspectRatioImagePanel(images.getIcon()), 0.1f, 0.1f, 0.9f, 0.9f);
		}
	}
}
