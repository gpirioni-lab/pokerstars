package com.pokerstars.mpbba.impl.styler;

public interface StyleConstants {

    public interface PropertyNames {
        public static final String ALL_CAPS = "all-caps";
        public static final String ANCHOR = "anchor";
        public static final String BACKGROUND = "background";
        public static final String BASE = "base";
        public static final String COLOR = "color";
        public static final String DISABLE_GESTURES = "disable-gestures";
        public static final String FLOATING_VIEW_MOVABLE = "movable";
        public static final String FLOATING_VIEW_OFFSET_X = "offset-x";
        public static final String FLOATING_VIEW_OFFSET_Y = "offset-y";
        public static final String FONT = "font";
        public static final String FONT_SIZE = "font-size";
        public static final String HEIGHT = "height";
        public static final String HIDDEN = "hidden";
        public static final String HTML_TEXT_COLOR = "html-body-text-color";
        public static final String IMAGE = "image";
        public static final String IMAGE_PRESSED = "image-pressed";
        public static final String ITEM_HEIGHT_DP = "android-item-height";
        public static final String LEFT_SIDE_WIDTH = "left-side-width";
        public static final String MARGIN = "margin";
        public static final String NAVIGATION_INSET_START = "navigation_inset_start";
        public static final String PADDING = "padding";
        public static final String PLAIN_BORDER_BOTTOM_COLOR = "border-bottom-color";
        public static final String PLAIN_NAV_BAR_BG_COLOR = "navbar-text-bg-color";
        public static final String PLAIN_NAV_BAR_TEXT_COLOR = "navbar-text-color";
        public static final String RIGHT_SIDE_WIDTH = "right-side-width";
        public static final String WIDTH = "width";
        public static final String WINDOW_PADDING = "window-padding";
    }

    public interface SpecialSymbols {
        public static final String MULTIPLE_CHOICE_KEY = "_KEY_";
        public static final String PLACEHOLDER_END = "}";
        public static final String PLACEHOLDER_SEPARATOR = ".";
        public static final String PLACEHOLDER_START = "{";
        public static final String STRING_ARRAY_DELIM_REGEX = " ";
        public static final String STYLE_COLOR_PREFIX = "#";
        public static final String STYLE_LOCAL_RESOURCE_PREFIX = "&";
        public static final String STYLE_PATH_DELIM = ".";
        public static final String STYLE_REFERENCE_PREFIX = "@";
        public static final String WILD_CARD = "*";
    }

    public interface StyleNames {
        public static final String BACK_BUTTON = "close-button";
        public static final String CLOSE = "close";
        public static final String DIALOG = "dialog";
        public static final String DRAWER = "drawer";
        public static final String DRAWER_BUTTON = "drawer-button";
        public static final String MINIMIZE = "minimize";
        public static final String NAVIGATION_BAR = "navigation-bar";
        public static final String PLATFORM_DEFAULT_FLOATING_VIEW = "@platform-default-floating-view";
        public static final String PLATFORM_GENERAL = "@platform-general";
        public static final String PLATFORM_HTML_MESSAGE_DIALOG = "@platform-html-message-dialog";
        public static final String PLATFORM_HTML_MESSAGE_DIALOG_NO_PADDING = "@platform-html-message-dialog-no-padding";
        public static final String PLATFORM_SCREEN_BIG_DIALOG_NO_CLOSE_BUTTON_STYLE = "@platform-screen-big-dialog-no-close-button";
        public static final String PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE = "@platform-screen-big-dialog-no-navigation-bar";
        public static final String PLATFORM_SCREEN_BIG_DIALOG_STYLE = "@platform-screen-big-dialog";
        public static final String PLATFORM_STYLE = "@platform-screen";
        public static final String TAB_BAR = "tab-bar";
        public static final String TITLE_TEXT = "title-text";
    }

    public interface SystemFontNames {
        public static final String DEFAULT = "default";
        public static final String MONOSPACE = "monospace";
        public static final String SANS_SERIF = "sans-serif";
        public static final String SERIF = "serif";
        public static final String SYSTEM_BOLD = "system-bold";
    }
}
