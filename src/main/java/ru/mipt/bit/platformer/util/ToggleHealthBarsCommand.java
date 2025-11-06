package ru.mipt.bit.platformer.util;

import ru.mipt.bit.platformer.GameDesktopLauncher;

public class ToggleHealthBarsCommand implements Command {
    private final GameDesktopLauncher game;

    public ToggleHealthBarsCommand(GameDesktopLauncher game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.toggleHealthBars();
    }
}