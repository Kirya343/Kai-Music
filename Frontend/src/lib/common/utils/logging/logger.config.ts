
import type { LoggerConfig } from "./logger";
import { LoggerFactory } from "./logger";

const config: LoggerConfig = {
    defaultLevel: "NONE",

    categories: {
        Audio: {
            AudioBufferManager: "INFO",
            MediaSource: "NONE",
            Playback: "NONE",
            PlaybackController: "NONE"
        },
        WebSocket: "ERROR",
        GlobalContext: "INFO",

        HTTP: "NONE",

        Pages: {
            Room: "INFO",
            Main: "INFO",
        },

        Data: {
            Room: "NONE",
            Playlist: "NONE"
        },

        ContextMenuProvider: "NONE"
    },

    isGroupCollapsed: false
};

export const loggerFactory = new LoggerFactory(config);