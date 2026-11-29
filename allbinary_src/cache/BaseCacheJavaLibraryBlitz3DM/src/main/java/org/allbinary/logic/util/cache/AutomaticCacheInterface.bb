; jpackage org.allbinary.logic.util.cache
; jinterface AutomaticCacheInterface extends CacheInterface
; jabstract AutomaticCacheInterface get_1
Global AutomaticCacheInterface__sinit% = 0
Function AutomaticCacheInterface__clinit%()
    If (AutomaticCacheInterface__sinit <> 0) Then
        Return 0
    EndIf
    AutomaticCacheInterface__sinit = 1
    Return 0
    Return 0
End Function

