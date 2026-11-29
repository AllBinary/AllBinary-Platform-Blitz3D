; jpackage org.allbinary.graphics.opengles
; jclass OpenGLFeatureUtil extends Object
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
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureUtil__initFields(this)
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
    Return 0
    Return 0
    Return 0
End Function

