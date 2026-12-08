import { IAudio } from "@audio";
import { useEffect, useMemo, useState } from "react";
import styles from "./LibraryPage.module.scss"
import AudioFileModal from "@/components/modals/AudioFileModal/AudioFileModal";
import LibraryTrack from "@/components/ui/track/variations/LibraryTrack";
import { usePlaybackPlaylist, usePlaybackState } from "@playback";
import SelectableList from "@/components/ui/SelectableList/SelectableList";
import Loader from "@/components/ui/Loader/Loader";
import { libraryService } from "@library";
import LibraryPlaylistCard from "@/components/ui/playlist/LibraryPlaylistCard/LibraryPlaylistCard";
import { useNavigate, useSearchParams } from "react-router-dom";
import PageLayout from "@/components/layout/PageLayout/PageLayout";

const LibraryPage = () => {

    const [selectMode, setSelectMode] = useState<boolean>(false);

    const [searchParams] = useSearchParams(); 

    const query = searchParams.get("query") ?? "";
    const page = Number(searchParams.get("page") ?? 0);
    const params = searchParams.get("params") ?? "";
    
    const {
        audiosPage,
        playlistsPage,
        loading,
        changeAudioPage
    } = libraryService.useLibrary(query, page, params);

    console.log(query, page)
    console.log(audiosPage, playlistsPage)

    const [audioFileView, setAudioFileView] = useState<IAudio | null>(null);
    const navigate = useNavigate()

    const { playbackState } = usePlaybackState();
    const { playbackPlaylist } = usePlaybackPlaylist();

    const playingAudioId = useMemo(() => {
        return playbackPlaylist?.queue?.find(
            item => item.id === playbackState?.entryId
        )?.audio.id;
    }, [playbackPlaylist?.queue, playbackState?.entryId]);

    return (
        <PageLayout header={"Library"}>
            <div className={styles.playlists}>
                {playlistsPage?.content.map(playlist => (
                    <LibraryPlaylistCard
                        onClick={() => navigate(`/app/playlists/${playlist.id}`)}
                        key={playlist.id}
                        playlist={playlist}
                    />
                ))}
            </div>
            
            {/* audios */}
            <Loader loadingActive={loading}>
                <SelectableList
                    className={styles.trackList}
                    data={(audiosPage?.content ?? [])
                        .toSorted((a, b) => a.id - b.id)
                        .map((audio, idx) => ({
                            id: audio.id,
                            node: (
                                <LibraryTrack
                                    key={idx}
                                    audio={audio}
                                    trackNumber={idx + 1}
                                    importPlaylistId={playbackPlaylist?.id}
                                    openEditModal={setAudioFileView}
                                    playing={playingAudioId === audio.id}
                                />
                            )
                        }))}
                    extraActions={[]}
                    selectMode={selectMode}
                    setSelectMode={setSelectMode}
                    trackedItem={playbackState?.entryId}
                    initialVisible={50}
                    pagination={audiosPage ? {
                        page: audiosPage.page.number,
                        totalPages: audiosPage.page.totalPages,
                        onPageChange: (i) => changeAudioPage(i)
                    } : undefined}
                />
            </Loader>

            <AudioFileModal 
                audioFile={audioFileView} 
                onClose={() => setAudioFileView(null)} 
            />
        </PageLayout>
    )
}

export default LibraryPage;