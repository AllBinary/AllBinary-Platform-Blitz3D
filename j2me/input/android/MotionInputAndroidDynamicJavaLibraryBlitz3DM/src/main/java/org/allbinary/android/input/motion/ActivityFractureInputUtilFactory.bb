; jpackage org.allbinary.android.input.motion
; jclass ActivityFractureInputUtilFactory extends Object
Global ActivityFractureInputUtilFactory__sinit% = 0
Function ActivityFractureInputUtilFactory__clinit%()
    If (ActivityFractureInputUtilFactory__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureInputUtilFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ActivityFractureInputUtilFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActivityFractureInputUtilFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureInputUtilFactory__initFields(this)
    Return 0
End Function
Function ActivityFractureInputUtilFactory__new_0%()
    Local this%
    ActivityFractureInputUtilFactory__clinit()
    this = jnew(jcid_ActivityFractureInputUtilFactory, jsize_ActivityFractureInputUtilFactory)
    ActivityFractureInputUtilFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureInputUtilFactory__s_getInstance_0%()
    Local l_SDK_VERSION%
    ActivityFractureInputUtilFactory__clinit()
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION <= 4) Then
        Return ActivityFractureUtilAPI1__s_getInstance_0()
    ElseIf (l_SDK_VERSION <= 15) Then
        Return ActivityFractureUtilAPI5__s_getInstance_0()
    ElseIf (l_SDK_VERSION <= 16) Then
        Return ActivityFractureUtilAPI16__s_getInstance_0()
    Else
        Return ActivityFractureUtilAPI19__s_getInstance_0()
    EndIf
    Return 0
    Return 0
End Function

