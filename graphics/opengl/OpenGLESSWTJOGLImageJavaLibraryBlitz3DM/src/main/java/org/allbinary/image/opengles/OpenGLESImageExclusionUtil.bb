; jpackage org.allbinary.image.opengles
; jclass OpenGLESImageExclusionUtil extends Object
; jfield OpenGLESImageExclusionUtil EXCLUSION list
Global OpenGLESImageExclusionUtil__sinit% = 0
Global OpenGLESImageExclusionUtil__sv_instance% = 0
Function OpenGLESImageExclusionUtil__sget_instance%()
    OpenGLESImageExclusionUtil__clinit()
    Return OpenGLESImageExclusionUtil__sv_instance
    Return 0
End Function
Function OpenGLESImageExclusionUtil__sset_instance%(v%)
    OpenGLESImageExclusionUtil__clinit()
    OpenGLESImageExclusionUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESImageExclusionUtil__clinit%()
    If (OpenGLESImageExclusionUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImageExclusionUtil__sinit = 1
    Object__clinit()
    OpenGLESImageExclusionUtil__sv_instance = OpenGLESImageExclusionUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__initFields%(this%)
    OpenGLESImageExclusionUtil__uset_EXCLUSION(this, jr_str(jls_47a282dfe68a42d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageExclusionUtil__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__s_getInstance_0%()
    OpenGLESImageExclusionUtil__clinit()
    Return OpenGLESImageExclusionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESImageExclusionUtil__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__new_0%()
    Local this%
    OpenGLESImageExclusionUtil__clinit()
    this = jnew(jcid_OpenGLESImageExclusionUtil, jsize_OpenGLESImageExclusionUtil)
    OpenGLESImageExclusionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESImageExclusionUtil__m_isCustomScaling_1__pO%(this%, p_image%)
    Local l_image%, l_imageName%, jt_0%, l_isNormalScaling%, l_size%, l_name%, l_index%, jfirst_N70735%
    l_image = p_image
    l_imageName = jm_getName_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_size_0(OpenGLESImageExclusionUtil__uget_list(this)) = 0)
    If Not jt_0 Then
        jt_0 = (jm_startsWith_1__hS(l_imageName, OpenGLESImageExclusionUtil__uget_EXCLUSION(this)) <> 0)
    EndIf
    l_isNormalScaling = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isNormalScaling <> 0) Then
        Return 0
    Else
        l_size = jm_size_0(OpenGLESImageExclusionUtil__uget_list(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_name = 0
        l_index = 0
        jfirst_N70735 = 1
        Repeat
            If (Not jfirst_N70735) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70735 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_name = jm_get_1__hI(OpenGLESImageExclusionUtil__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_startsWith_1__hS(l_imageName, l_name) <> 0) Then
                l_isNormalScaling = 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_isNormalScaling <> 0) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_47a282dfe68a42d3 "font"

