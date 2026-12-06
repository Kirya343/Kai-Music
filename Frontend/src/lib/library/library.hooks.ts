import { useCallback, useEffect, useState } from "react"
import * as api from "./library.api"
import { IPage } from "@common"
import { IAudio } from "@audio"
import { Playlist } from "@playlist"

/**
 * Controls data for audio library
 * 
 * Creates voids and states
 * 
 * @returns data to view the library tracks and voids to filter the list
 */
export const useLibrary = () => {

    const [audiosPage, setAudiosPage] = useState<IPage<IAudio> | null>(null)
    const [playlistsPage, setPlaylistsPage] = useState<IPage<Playlist> | null>(null)
    
    /** List of current uploads */
    const [loading, setLoading] = useState<boolean>(true)

    const [searchQuery, setSearchQuery] = useState<string>("")
    const [page, setPage] = useState<number>(0)
    
    const loadLibrary = useCallback(async (searchQuery: string, page: number) => {
        try {
            const res = await api.loadLibrary(searchQuery, page, 50);

            if (res.data.audios) {
                setAudiosPage(res.data.audios)
            }
            if (res.data.playlists) {
                setPlaylistsPage(res.data.playlists)
            }
        } finally {
            setLoading(false)
        }
    }, [setLoading])

    useEffect(() => {
        loadLibrary(searchQuery, page)
    }, [searchQuery, page])

    useEffect(() => {
        console.log(loading)
    }, [loading])

    return { 
        setSearchQuery, searchQuery,
        audiosPage, playlistsPage, loading,

        page, setPage
    };
}