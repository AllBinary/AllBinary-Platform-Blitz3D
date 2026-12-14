; jpackage org.allbinary.graphics.opengles
; jclass OpenGLOptions extends Object
Global OpenGLOptions__sinit% = 0
Function OpenGLOptions__clinit%()
    If (OpenGLOptions__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLOptions__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLOptions__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLOptions__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLOptions__initFields(this)
    Return 0
End Function
Function OpenGLOptions__new_0%()
    Local this%
    OpenGLOptions__clinit()
    this = jnew(jcid_OpenGLOptions, jsize_OpenGLOptions)
    OpenGLOptions__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLOptions__m_init_0%(this%)
    Local l_openGLFeatureFactory%, l_openGLMultipleList%, l_openGLVersionSelectorMultipleList%
    Local l_openGLImageColorMultipleList%
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_OPENGL_OPTIONS(l_openGLFeatureFactory)) <> 0) Then
        l_openGLMultipleList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_openGLMultipleList, jgetf_OPENGL(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hSO__xString_BasicArrayList(GameFeatureChoiceGroups__s_getMultipleInstance_0(), jr_str(jls_8647ec2c84c4d849), l_openGLMultipleList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_openGLVersionSelectorMultipleList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_openGLVersionSelectorMultipleList, jgetf_OPENGL_AUTO_SELECT(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_openGLVersionSelectorMultipleList, jgetf_OPENGL_MINIMUM(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hSO__xString_BasicArrayList(GameFeatureChoiceGroups__s_getExclusiveInstance_0(), jr_str(jls_09e35397486c2728), l_openGLVersionSelectorMultipleList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_openGLImageColorMultipleList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_openGLImageColorMultipleList, jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_openGLImageColorMultipleList, jgetf_IMAGE_COLOR_DEPTH_8888(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hSO__xString_BasicArrayList(GameFeatureChoiceGroups__s_getExclusiveInstance_0(), jr_str(jls_b84ec3a87120d56c), l_openGLImageColorMultipleList)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_09e35397486c2728 "OpenGL Version Selector"
; jstr jls_8647ec2c84c4d849 "OpenGL (Complete Restart)"
; jstr jls_b84ec3a87120d56c "OpenGL Image Color RGBA"

