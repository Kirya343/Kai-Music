import { IAudio } from "@audio";
import { IPage } from "@common";
import { Playlist } from "@playlist";

export interface ILibraryResponse {
    audios?: IPage<IAudio>;
    playlists?: IPage<Playlist>;
}