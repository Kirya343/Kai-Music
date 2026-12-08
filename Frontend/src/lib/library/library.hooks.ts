import { useCallback, useEffect, useState } from "react"
import * as api from "./library.api"
import { IPage } from "@common"
import { IAudio } from "@audio"
import { Playlist } from "@playlist"
import { useNavigate } from "react-router-dom"

/**
 * Controls data for audio library
 * 
 * Creates voids and states
 * 
 * @returns data to view the library tracks and voids to filter the list
 */
export const useLibrary = (
    searchQuery: string = "", 
    page: number = 0, 
    params: string = ""
) => {

    const [audiosPage, setAudiosPage] = useState<IPage<IAudio> | null>(null)
    const [playlistsPage, setPlaylistsPage] = useState<IPage<Playlist> | null>(null)
    
    /** List of current uploads */
    const [loading, setLoading] = useState<boolean>(true)
    const navigate = useNavigate();
    
    const loadLibrary = useCallback(async () => {
        try {
            const query = `${params} ${searchQuery}`.trim();

            console.log("query", query)

            const res = await api.loadLibrary(query, page, 10);

            console.log(res.data)

            if (res.data.audios !== undefined) {
                setAudiosPage(res.data.audios)
            }
            if (res.data.playlists !== undefined) {
                setPlaylistsPage(res.data.playlists)
            }
        } finally {
            setLoading(false)
        }
    }, [searchQuery, page, params])

    useEffect(() => {
        loadLibrary()
    }, [searchQuery, page, params])

    const changeAudioPage = (page: number) => {
        if (params.includes("include:audios")) {
            navigate(`/app/library?query=${searchQuery}&page=${page}&params=${params}`)
        } else {

            const clearedParams = params.replace(/include:\S+\s*/g, "").trim();
            const newParams = `include:audios ${clearedParams}`.trim()

            navigate(`/app/library?query=${searchQuery}&page=${page}&params=${newParams}`)
        }
    }

    return { 
        audiosPage, playlistsPage, loading,
        changeAudioPage,
    };
}