; jpackage org.allbinary.graphics.opengles
; jclass OpenGLLogUtil extends Object
; jfield OpenGLLogUtil MAX_TEXTURE LOG_ERROR IMAGE
Global OpenGLLogUtil__sinit% = 0
Global OpenGLLogUtil__sv_instance% = 0
Function OpenGLLogUtil__sget_instance%()
    OpenGLLogUtil__clinit()
    Return OpenGLLogUtil__sv_instance
    Return 0
End Function
Function OpenGLLogUtil__sset_instance%(v%)
    OpenGLLogUtil__clinit()
    OpenGLLogUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLLogUtil__clinit%()
    If (OpenGLLogUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLLogUtil__sinit = 1
    Object__clinit()
    OpenGLLogUtil__sv_instance = OpenGLLogUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLLogUtil__initFields%(this%)
    OpenGLLogUtil__uset_MAX_TEXTURE(this, jr_str(jls_fd1f8ca572bba2d9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLLogUtil__uset_LOG_ERROR(this, jr_str(jls_87e71ae3cae48999))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLLogUtil__uset_IMAGE(this, jr_str(jls_6059e030285f2760))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLLogUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLLogUtil__initFields(this)
    Return 0
End Function
Function OpenGLLogUtil__new_0%()
    Local this%
    OpenGLLogUtil__clinit()
    this = jnew(jcid_OpenGLLogUtil, jsize_OpenGLLogUtil)
    OpenGLLogUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLLogUtil__s_getInstance_0%()
    OpenGLLogUtil__clinit()
    Return OpenGLLogUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLLogUtil__m_logError_1__pO%(this%, p_gl%)
    Local l_gl%, l_error%, l_stringBuffer%, l_maxTextureSize%
    l_gl = p_gl
    l_error = jm_glGetError_0(l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_error <> GL10__sget_GL_NO_ERROR()) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_GL_ERROR_LABEL(OpenGLStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_error)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_error = 1281) Then
            jm_append_1__hS(l_stringBuffer, OpenGLLogUtil__uget_MAX_TEXTURE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_maxTextureSize = jr_newArray(1)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_glGetIntegerv_3__hIAI(l_gl, GL10__sget_GL_MAX_TEXTURE_SIZE(), l_maxTextureSize, 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, jr_aget(l_maxTextureSize, 0))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_error = 1280) Then
            PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, jgetf_SET(OpenGLStrings__s_getInstance_0()))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            ForcedLogUtil__s_log_2__hSO(jm_toString_0(l_stringBuffer), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLLogUtil__m_logError_2__pOO%(this%, p_gl%, p_image%)
    Local l_gl%, l_image%, l_error%, l_stringBuffer%, l_maxTextureSize%
    l_gl = p_gl
    l_image = p_image
    l_error = jm_glGetError_0(l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_error <> GL10__sget_GL_NO_ERROR()) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_GL_ERROR_LABEL(OpenGLStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_error)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_error = 1281) Then
            jm_append_1__hS(l_stringBuffer, OpenGLLogUtil__uget_MAX_TEXTURE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_maxTextureSize = jr_newArray(1)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_glGetIntegerv_3__hIAI(l_gl, GL10__sget_GL_MAX_TEXTURE_SIZE(), l_maxTextureSize, 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, jr_aget(l_maxTextureSize, 0))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, OpenGLLogUtil__uget_IMAGE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_image))
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, OpenGLLogUtil__uget_LOG_ERROR(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6059e030285f2760 " Image: "
; jstr jls_87e71ae3cae48999 "logError"
; jstr jls_fd1f8ca572bba2d9 " Max Texture Size: "

