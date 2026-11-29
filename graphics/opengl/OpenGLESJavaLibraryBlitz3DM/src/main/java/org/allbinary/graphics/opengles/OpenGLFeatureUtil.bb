; jpackage org.allbinary.graphics.opengles
; jclass OpenGLFeatureUtil extends Object
; jfield OpenGLFeatureUtil anyThreed
Global OpenGLFeatureUtil__sinit% = 0
Global OpenGLFeatureUtil__sv_instance% = 0
Function OpenGLFeatureUtil__sget_instance%()
    OpenGLFeatureUtil__clinit()
    Return OpenGLFeatureUtil__sv_instance
    Return 0
End Function
Function OpenGLFeatureUtil__sset_instance%(v%)
    OpenGLFeatureUtil__clinit()
    OpenGLFeatureUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLFeatureUtil__clinit%()
    If (OpenGLFeatureUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureUtil__sinit = 1
    Object__clinit()
    OpenGLFeatureUtil__sv_instance = OpenGLFeatureUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLFeatureUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLFeatureUtil__s_getInstance_0%()
    OpenGLFeatureUtil__clinit()
    Return OpenGLFeatureUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLFeatureUtil__init_0%(this%)
    Local l_openGLConfiguration%, l_features%, l_openGLFeatureFactory%, jt_0%, jt_1%, jt_2%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureUtil__initFields(this)
    l_openGLConfiguration = OpenGLConfiguration__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_2 = this
    jt_1 = (jm_isOpenGL_0(l_openGLConfiguration) <> 0)
    If jt_1 Then
        jt_0 = (jm_isFeature_1__hU(l_features, jgetf_OPENGL_2D_AND_3D(l_openGLFeatureFactory)) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_isFeature_1__hU(l_features, jgetf_OPENGL_3D(l_openGLFeatureFactory)) <> 0)
        EndIf
        jt_1 = (jt_0)
    EndIf
    OpenGLFeatureUtil__uset_anyThreed(jt_2, jt_1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLFeatureUtil__new_0%()
    Local this%
    OpenGLFeatureUtil__clinit()
    this = jnew(jcid_OpenGLFeatureUtil, jsize_OpenGLFeatureUtil)
    OpenGLFeatureUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLFeatureUtil__m_isAnyThreed_0%(this%)
    Return OpenGLFeatureUtil__uget_anyThreed(this)
    Return 0
    Return 0
End Function

