; jpackage org.allbinary.media.audio
; jclass SecondaryPlayerQueueFactory extends Object
Global SecondaryPlayerQueueFactory__sinit% = 0
Global SecondaryPlayerQueueFactory__sv_SINGLETON% = 0
Function SecondaryPlayerQueueFactory__sget_SINGLETON%()
    SecondaryPlayerQueueFactory__clinit()
    Return SecondaryPlayerQueueFactory__sv_SINGLETON
    Return 0
End Function
Function SecondaryPlayerQueueFactory__sset_SINGLETON%(v%)
    SecondaryPlayerQueueFactory__clinit()
    SecondaryPlayerQueueFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function SecondaryPlayerQueueFactory__clinit%()
    If (SecondaryPlayerQueueFactory__sinit <> 0) Then
        Return 0
    EndIf
    SecondaryPlayerQueueFactory__sinit = 1
    Object__clinit()
    SecondaryPlayerQueueFactory__sv_SINGLETON = PlayerQueue__new_1(4)
    Return 0
    Return 0
End Function
Function SecondaryPlayerQueueFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SecondaryPlayerQueueFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SecondaryPlayerQueueFactory__initFields(this)
    Return 0
End Function
Function SecondaryPlayerQueueFactory__new_0%()
    Local this%
    SecondaryPlayerQueueFactory__clinit()
    this = jnew(jcid_SecondaryPlayerQueueFactory, jsize_SecondaryPlayerQueueFactory)
    SecondaryPlayerQueueFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SecondaryPlayerQueueFactory__s_getInstance_0%()
    SecondaryPlayerQueueFactory__clinit()
    Return SecondaryPlayerQueueFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function

