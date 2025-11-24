package org.example.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InputViewTest {

    @Test
    @DisplayName("quit 명령어를 감지한다")
    void isQuitCommand() {
        InputView inputView = new InputView();

        assertThat(inputView.isQuitCommand("q")).isTrue();
        assertThat(inputView.isQuitCommand("Q")).isTrue();
        assertThat(inputView.isQuitCommand("quit")).isFalse();
    }
}
