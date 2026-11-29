; jpackage org.allbinary.android.input.motion.button
; jclass TouchButtonAndroidResources extends Init
Global TouchButtonAndroidResources__sinit% = 0
Function TouchButtonAndroidResources__clinit%()
    If (TouchButtonAndroidResources__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonAndroidResources__sinit = 1
    Init__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonAndroidResources__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonAndroidResources__init_0%(this%)
    Init__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchButtonAndroidResources__initFields(this)
    Return 0
End Function
Function TouchButtonAndroidResources__new_0%()
    Local this%
    TouchButtonAndroidResources__clinit()
    this = jnew(jcid_TouchButtonAndroidResources, jsize_TouchButtonAndroidResources)
    TouchButtonAndroidResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonAndroidResources__m_init_0%(this%)
    Return 0
    Return 0
End Function

