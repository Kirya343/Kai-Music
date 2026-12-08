import { playlistService } from "@playlist";
import { TrashIcon } from "@/assets/icons";
import { IQueueItem, playbackService, usePlaybackControls, usePlaybackPlaylist, usePlaybackState } from "@playback";
import { HTMLAttributes, useMemo } from "react";
import { ITrackAction } from "../types";
import Track from "../Track/Track";

/** Props for the PlaybackQueueTrack component */
interface PlaybackQueueTrackProps extends HTMLAttributes<HTMLDivElement> {

    /** Playlist queue item with audio metadata to display */
    queueItem: IQueueItem, 
    
    /** Apply the playing style and display the playback indicator. */
    playing: boolean
}

/** Displays audio track in the RoomPage */
const PlaybackQueueTrack = ({
    queueItem,
    playing,
    ...props
}: PlaybackQueueTrackProps) => {

    const { playbackState } = usePlaybackState();
    const { playbackPlaylist } = usePlaybackPlaylist();
    const { togglePlay } = usePlaybackControls();

    const handleTrackClick = async (qiId: number) => {

        if (playbackState?.entryId === qiId) {
            togglePlay()
        } else {
            playbackService.changeTrack(qiId)
        }
    }

    const actions: ITrackAction[] = useMemo(
        () => playbackPlaylist?.id ? [{
            icon: <TrashIcon/>,
            title: "Delete audio",
            func: () => playlistService.removeEntry(playbackPlaylist?.id, queueItem)
        }] : [], [])

    return (
        <Track
            onClick={() => handleTrackClick(queueItem.id)}
            audio={queueItem.audio}
            trackNumber={queueItem.position + 1}
            noBorder
            actions={actions}
            visualProps={{
                id: true,
                title: true,
                artist: true,
                album: false,
                duration: false
            }}

            playing={playing}

            settings={{
                body: {
                    artwork: {
                        size: "sm",
                        rounded: "md"
                    }
                }
            }}

            {...props}
        />
    )
}

export default PlaybackQueueTrack;