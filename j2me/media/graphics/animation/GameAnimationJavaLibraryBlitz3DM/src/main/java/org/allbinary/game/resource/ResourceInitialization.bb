; jpackage org.allbinary.game.resource
; jclass ResourceInitialization extends Init
Global ResourceInitialization__sinit% = 0
Function ResourceInitialization__clinit%()
    If (ResourceInitialization__sinit <> 0) Then
        Return 0
    EndIf
    ResourceInitialization__sinit = 1
    Init__clinit()
    Return 0
    Return 0
End Function
Function ResourceInitialization__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResourceInitialization__init_0%(this%)
    Init__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ResourceInitialization__initFields(this)
    Return 0
End Function
Function ResourceInitialization__new_0%()
    Local this%
    ResourceInitialization__clinit()
    this = jnew(jcid_ResourceInitialization, jsize_ResourceInitialization)
    ResourceInitialization__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

