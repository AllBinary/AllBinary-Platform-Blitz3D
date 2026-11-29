; jpackage org.allbinary.graphics.opengles
; jclass OpenGLVUtilBase extends Object
Global OpenGLVUtilBase__sinit% = 0
Function OpenGLVUtilBase__clinit%()
    If (OpenGLVUtilBase__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLVUtilBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLVUtilBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLVUtilBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLVUtilBase__initFields(this)
    Return 0
End Function
Function OpenGLVUtilBase__new_0%()
    Local this%
    OpenGLVUtilBase__clinit()
    this = jnew(jcid_OpenGLVUtilBase, jsize_OpenGLVUtilBase)
    OpenGLVUtilBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLVUtilBase__m_glTexEnvix_4__pOIII%(this%, p_gl%, p_target%, p_pname%, p_param%)
    Local l_gl%, l_target%, l_pname%, l_param%
    l_gl = p_gl
    l_target = p_target
    l_pname = p_pname
    l_param = p_param
    Return 0
    Return 0
End Function
Function OpenGLVUtilBase__m_glTexParameterix_4__pOIII%(this%, p_gl%, p_target%, p_pname%, p_param%)
    Local l_gl%, l_target%, l_pname%, l_param%
    l_gl = p_gl
    l_target = p_target
    l_pname = p_pname
    l_param = p_param
    Return 0
    Return 0
End Function
Function OpenGLVUtilBase__m_glGenerateMipmap_4__pOIIZ%(this%, p_gl%, p_textureId%, p_target%, p_generateMipMap%)
    Local l_gl%, l_textureId%, l_target%, l_generateMipMap%
    l_gl = p_gl
    l_textureId = p_textureId
    l_target = p_target
    l_generateMipMap = p_generateMipMap
    Return 0
    Return 0
End Function

