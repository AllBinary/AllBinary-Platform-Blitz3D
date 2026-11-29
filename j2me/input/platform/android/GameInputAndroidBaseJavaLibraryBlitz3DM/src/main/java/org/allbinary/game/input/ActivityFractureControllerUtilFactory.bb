; jpackage org.allbinary.game.input
; jclass ActivityFractureControllerUtilFactory extends Object
Global ActivityFractureControllerUtilFactory__sinit% = 0
Function ActivityFractureControllerUtilFactory__clinit%()
    If (ActivityFractureControllerUtilFactory__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureControllerUtilFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ActivityFractureControllerUtilFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActivityFractureControllerUtilFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureControllerUtilFactory__initFields(this)
    Return 0
End Function
Function ActivityFractureControllerUtilFactory__new_0%()
    Local this%
    ActivityFractureControllerUtilFactory__clinit()
    this = jnew(jcid_ActivityFractureControllerUtilFactory, jsize_ActivityFractureControllerUtilFactory)
    ActivityFractureControllerUtilFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureControllerUtilFactory__s_getInstance_0%()
    Local l_SDK_VERSION%
    ActivityFractureControllerUtilFactory__clinit()
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION <= 8) Then
        Return AndroidAPI1KeyFactory__s_getInstance_0()
    ElseIf (l_SDK_VERSION <= 11) Then
        Return AndroidAPI9KeyFactory__s_getInstance_0()
    Else
        Return AndroidAPI12KeyFactory__s_getAPI12Instance_0()
    EndIf
    Return 0
    Return 0
End Function

