; jpackage org.allbinary.logic.util.cache
; jinterface PoolInterface extends CacheInterface
; jabstract PoolInterface remove_1
Global PoolInterface__sinit% = 0
Function PoolInterface__clinit%()
    If (PoolInterface__sinit <> 0) Then
        Return 0
    EndIf
    PoolInterface__sinit = 1
    Return 0
    Return 0
End Function

