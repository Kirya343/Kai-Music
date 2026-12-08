import { IAudio } from "@audio";
import { HTMLAttributes } from "react";
import styles from "./TrackBody.module.scss";
import { TrackMetadata } from "../TrackMetadata/TrackMetadata";
import { TrackVisualParameters } from "../../types";
import { Artwork, ArtworkSettings } from "@/components/ui/Artwork/Artwork";

export interface TrackBodySettings {
    artwork?: ArtworkSettings
}
interface TrackBodyProps {
    audio: IAudio;
    trackNumber?: number;
    visualProps?: TrackVisualParameters;
    playing: boolean;
    onClick?: HTMLAttributes<HTMLDivElement>["onClick"];
    settings?: TrackBodySettings;
}

export const TrackBody = ({
    audio,
    trackNumber,
    visualProps,
    playing,
    onClick,
    settings
}: TrackBodyProps) => {
    return (
        <div className={styles.body} onClick={onClick}>
            <Artwork
                src={audio.coverUrl}
                title={`${audio.title}-${audio.artist}`}
                {...settings?.artwork}
            />

            <TrackMetadata
                audio={audio}
                trackNumber={trackNumber}
                visualProps={visualProps}
                playing={playing}
            />
        </div>
    );
};