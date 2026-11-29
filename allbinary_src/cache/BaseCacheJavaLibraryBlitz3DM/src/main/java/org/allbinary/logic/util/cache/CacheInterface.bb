; jpackage org.allbinary.logic.util.cache
; jinterface CacheInterface
; jabstract CacheInterface add_1
; jabstract CacheInterface addArray_1
; jabstract CacheInterface clear_0
Global CacheInterface__sinit% = 0
Function CacheInterface__clinit%()
    If (CacheInterface__sinit <> 0) Then
        Return 0
    EndIf
    CacheInterface__sinit = 1
    Return 0
    Return 0
End Function

