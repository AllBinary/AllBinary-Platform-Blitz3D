; jpackage org.allbinary.media.audio
; jclass PrimaryPlayerQueueFactory extends Object
Global PrimaryPlayerQueueFactory__sinit% = 0
Global PrimaryPlayerQueueFactory__sv_SINGLETON% = 0
Function PrimaryPlayerQueueFactory__sget_SINGLETON%()
    PrimaryPlayerQueueFactory__clinit()
    Return PrimaryPlayerQueueFactory__sv_SINGLETON
    Return 0
End Function
Function PrimaryPlayerQueueFactory__sset_SINGLETON%(v%)
    PrimaryPlayerQueueFactory__clinit()
    PrimaryPlayerQueueFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PrimaryPlayerQueueFactory__clinit%()
    If (PrimaryPlayerQueueFactory__sinit <> 0) Then
        Return 0
    EndIf
    PrimaryPlayerQueueFactory__sinit = 1
    Object__clinit()
    PrimaryPlayerQueueFactory__sv_SINGLETON = PlayerQueue__new_1(4)
    Return 0
    Return 0
End Function
Function PrimaryPlayerQueueFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PrimaryPlayerQueueFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PrimaryPlayerQueueFactory__initFields(this)
    Return 0
End Function
Function PrimaryPlayerQueueFactory__new_0%()
    Local this%
    PrimaryPlayerQueueFactory__clinit()
    this = jnew(jcid_PrimaryPlayerQueueFactory, jsize_PrimaryPlayerQueueFactory)
    PrimaryPlayerQueueFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimaryPlayerQueueFactory__s_getInstance_0%()
    PrimaryPlayerQueueFactory__clinit()
    Return PrimaryPlayerQueueFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function

