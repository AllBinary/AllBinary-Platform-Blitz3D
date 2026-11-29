; jpackage org.allbinary.graphics.opengles.shader
; jclass ShaderManager extends Object
; jfield ShaderManager commonStrings LOAD_SHADER __VERSION__ GL_VERTEX_SHADER GL_FRAGMENT_SHADER
Global ShaderManager__sinit% = 0
Global ShaderManager__sv_instance% = 0
Function ShaderManager__sget_instance%()
    ShaderManager__clinit()
    Return ShaderManager__sv_instance
    Return 0
End Function
Function ShaderManager__sset_instance%(v%)
    ShaderManager__clinit()
    ShaderManager__sv_instance = v
    Return v
    Return 0
End Function
Function ShaderManager__clinit%()
    If (ShaderManager__sinit <> 0) Then
        Return 0
    EndIf
    ShaderManager__sinit = 1
    Object__clinit()
    ShaderManager__sv_instance = ShaderManager__new_2(($FFFFFFFF), ($FFFFFFFF))
    Return 0
    Return 0
End Function
Function ShaderManager__initFields%(this%)
    ShaderManager__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderManager__uset_LOAD_SHADER(this, jr_str(jls_eefcb709a82cd4d0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderManager__uset___VERSION__(this, jr_str(jls_3051ff3a28d9fd9b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShaderManager__s_getInstance_0%()
    ShaderManager__clinit()
    Return ShaderManager__sget_instance()
    Return 0
    Return 0
End Function
Function ShaderManager__init_2%(this%, p_GL_VERTEX_SHADER%, p_GL_FRAGMENT_SHADER%)
    Local l_GL_VERTEX_SHADER%, l_GL_FRAGMENT_SHADER%
    l_GL_VERTEX_SHADER = p_GL_VERTEX_SHADER
    l_GL_FRAGMENT_SHADER = p_GL_FRAGMENT_SHADER
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShaderManager__initFields(this)
    ShaderManager__uset_GL_VERTEX_SHADER(this, l_GL_VERTEX_SHADER)
    ShaderManager__uset_GL_FRAGMENT_SHADER(this, l_GL_FRAGMENT_SHADER)
    Return 0
    Return 0
End Function
Function ShaderManager__new_2%(p_GL_VERTEX_SHADER%, p_GL_FRAGMENT_SHADER%)
    Local this%
    ShaderManager__clinit()
    this = jnew(jcid_ShaderManager, jsize_ShaderManager)
    ShaderManager__init_2(this, p_GL_VERTEX_SHADER, p_GL_FRAGMENT_SHADER)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShaderManager__m_load_4__pOSAI%(this%, p_gl%, p_resource%, p_shaderAsStringArray%, p_shaderType%)
    Local l_gl%, l_resource%, l_shaderAsStringArray%, l_shaderType%
    l_gl = p_gl
    l_resource = p_resource
    l_shaderAsStringArray = p_shaderAsStringArray
    l_shaderType = p_shaderType
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function ShaderManager__m_loadShader_4__pOSOI%(this%, p_gl%, p_resource%, p_stringList%, p_shaderType%)
    Local l_gl%, l_resource%, l_stringList%, l_shaderType%
    l_gl = p_gl
    l_resource = p_resource
    l_stringList = p_stringList
    l_shaderType = p_shaderType
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
; jstr jls_3051ff3a28d9fd9b "__VERSION__"
; jstr jls_eefcb709a82cd4d0 "loadShader"

