import { Playlist } from "@playlist";
import KebabMenu, { IKebabAction } from "@/components/ui/KebabMenu/KebabMenu";
import { ReactNode } from "react";
import styles from "./LibraryPlaylistCard.module.scss";
import { Artwork } from "../../Artwork/Artwork";

interface IPlaylistAction {
    title: string;
    func: () => void;
    icon?: ReactNode;
}

interface LibraryPlaylistCardProps {
    playlist: Playlist;
    artworkUrl?: string;
    actions?: IPlaylistAction[];
    extraActions?: IKebabAction[];
    onClick?: () => void;
}

const LibraryPlaylistCard = ({
    playlist,
    actions,
    extraActions,
    onClick
}: LibraryPlaylistCardProps) => {
    return (
        <article className={styles.card} onClick={onClick}>
            <Artwork title={playlist.title} size="md" />

            <div className={styles.content}>
                <div className={styles.info}>
                    <span className={styles.title}>{playlist.title}</span>
                    <span className={styles.tracks}>
                        {playlist.queue?.length || 0} tracks
                    </span>
                </div>

                <div className={styles.actions}>
                    {actions?.map(action => (
                        <button
                            key={action.title}
                            title={action.title}
                            onClick={event => {
                                event.stopPropagation();
                                action.func();
                            }}
                        >
                            {action.icon}
                        </button>
                    ))}

                    {extraActions && (
                        <KebabMenu actions={extraActions} />
                    )}
                </div>
            </div>
        </article>
    );
};

export default LibraryPlaylistCard;