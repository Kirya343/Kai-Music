## 

Dependencies: 

playlist -> playback

playlist doesn't know about playback module and his responsibility
playback can use playlist's module api directly
playback(as child) can use playlists's services, but not its repositories, repositories doen't fall whithin the module's public api