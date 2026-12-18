import { IAudio } from "@audio";
import { IListeningRoom } from "@room";
import { IShortUser } from "@user";

/**
 * Represents an entry of playlist queue
 */
export interface IQueueItem {
    /** ID of queue entry */
    id: number;

    /** Position of the entry in queue */
    position: number;

    addedBy: string;

    /** Audio metadata of queue item */
    audio: IAudio;
}

/**
 * Represents the DTO to create new queue item
 */
export interface IQueueItemCreate {
    /** ID of the audio than adds to queue */
    audioId: number;

    /** Position of audui in queue */
    position?: number;
}

/**
 * Represents the state of playback
 */
export interface PlaybackState {

    /** User that initialized the update */
    user?: string;

    /** ID of the playing entry */
    entryId: number;

    /** Position on the audio */
    position: number;

    /** Is track paused */
    pause: boolean;
}

export enum PlaybackEventType {
    UNSUBSCRIBED = "UNSUBSCRIBED"
}

export interface PlaybackSyncState {
    server: PlaybackState | null;
    desired: PlaybackState | null;
    pending: boolean;
}

export enum PlaybackMode {
    NORMAL = "NORMAL",
    REPEAT_ALL = "REPEAT_ALL",
    SHUFFLE = "SHUFFLE",
    REPEAT_ONE = "REPEAT_ONE"
}

export enum PlaybackTargetType {
    ROOM = "ROOM",
    USER = "USER"
}

export interface PlaybackData {
    room?: IListeningRoom
    listeners?: IShortUser[]
}

export interface RoomPlaybackDTO {
    room: IListeningRoom;
    listeners: number; 
    audio?: IAudio;
}