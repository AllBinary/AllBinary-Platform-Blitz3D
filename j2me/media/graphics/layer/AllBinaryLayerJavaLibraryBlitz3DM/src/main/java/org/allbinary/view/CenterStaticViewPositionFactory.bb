; jpackage org.allbinary.view
; jclass CenterStaticViewPositionFactory extends Object
Global CenterStaticViewPositionFactory__sinit% = 0
Function CenterStaticViewPositionFactory__clinit%()
    If (CenterStaticViewPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    CenterStaticViewPositionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CenterStaticViewPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CenterStaticViewPositionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CenterStaticViewPositionFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CenterStaticViewPositionFactory__new_0%()
    Local this%
    CenterStaticViewPositionFactory__clinit()
    this = jnew(jcid_CenterStaticViewPositionFactory, jsize_CenterStaticViewPositionFactory)
    CenterStaticViewPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CenterStaticViewPositionFactory__m_getInstance_1__pI%(this%, p_z%)
    Local l_z%, l_displayInfoSingleton%
    l_z = p_z
    l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StaticViewPosition__new_3((jishr(jm_getLastWidth_0(l_displayInfoSingleton), 1)), (jishr(jm_getLastHeight_0(l_displayInfoSingleton), 1)), l_z)
    Return 0
    Return 0
End Function

