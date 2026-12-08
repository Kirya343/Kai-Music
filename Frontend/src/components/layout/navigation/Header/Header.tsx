import { Link, NavLink, useLocation, useNavigate, useSearchParams } from "react-router-dom";
import styles from "./Header.module.scss"
import { useAuth } from "@user";
import { PlaylistIcon, DoorIcon, LibraryIcon, UserIcon, HomeIcon } from "@/assets/icons";
import { useGlobal } from "@common";
import { ReactNode, useEffect, useState } from "react";
import clsx from "clsx";
import Logo from "@/components/ui/Logo/Logo";
import { usePlaybackData } from "@playback";
import { SearchInput } from "@/components/ui/SearchInput/SearchInput";

/**
 * interface for NavigationLink conponents
 * 
 * @param to link url
 * @param icon react-svg icon from local pack
 * @param title link title
 * @param condition condition to display link
 */
interface INavigationLink {
    to: string,
    icon: ReactNode,
    title: string,
    condition?: boolean
}

/**
 * Header is the layout component that contains navigation
 */
const Header = () => {

    const { user, isAuthenticated } = useAuth();
    const playbackData = usePlaybackData();
    const { isMobile } = useGlobal();
    const navigate = useNavigate();

    const [searchParams] = useSearchParams(); 

    const [searchQuery, setSearchQuery] = useState(searchParams.get("query") ?? "");

    /**
     * disabling on mobile displays
     */
    if (isMobile) return null;

    const links: INavigationLink[] = [
        { to: "/app", icon: <HomeIcon className={styles.linkIcon} />, title: "Home" },
        { to: "/app/room", icon: <DoorIcon className={styles.linkIcon} />, title: "Room", condition: !!playbackData.room }
    ]
    
    return (
        <header className={styles.header}>
            <div className={styles.headerContainer}>
                <div className={styles.logoContainer}>
                    <Logo/>
                </div>
                <div className={styles.navigation}>
                    {links.map(l => <NavigationLink key={l.title} link={l} />)}
                    <div className={styles.searchWrapper}>
                        <input
                            type="search"
                            value={searchQuery}
                            onChange={event => setSearchQuery(event.target.value)}
                            placeholder="What do you want to play?"
                            className={clsx(styles.searchInput)}
                            onKeyDown={event => {
                                if (event.key === "Enter") {
                                    navigate(`/app/library?query=${encodeURIComponent(searchQuery)}`);
                                }
                            }}
                        />

                        <NavLink to={"/app/library"} className={styles.libraryLink} > 
                            <LibraryIcon />
                        </NavLink>
                    </div>
                </div>
                <div className={styles.authenticationContainer}>
                    {isAuthenticated ? (
                        <Link to="/app/profile" className={styles.auth}>
                            <UserIcon className={styles.icon}/>
                            <span className={styles.userName}>{user?.name}</span>
                        </Link>
                    ) : (
                        <Link to="/login">Sign In</Link>
                    )}
                </div>
            </div>
        </header>
    )
}

/**
 *  NavigationLink is conponent to display navigation links
 */
const NavigationLink = ({ link }: { link: INavigationLink }) => {
    const location = useLocation();
    const isActive = link.to == location.pathname;

    return (link.condition ?? true) && (
        <NavLink to={link.to} className={clsx(styles.link, isActive && styles.active)}>
            {link.icon}
        </NavLink>
    )
}

export default Header;