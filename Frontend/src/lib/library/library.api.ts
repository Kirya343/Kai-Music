import { createApi } from "@common";
import { ILibraryResponse } from "./library.types";

const libraryApi = createApi('/library')

/**
 * Retrieves library
 */
export const loadLibrary = (query?: string, page?: number, size?: number) => 
    libraryApi.get<ILibraryResponse>("/search", { params: { page, size, query }})