; jpackage org.allbinary.graphics.threed
; jclass SWTJOGLProcessor extends Object implements Runnable
; jfield SWTJOGLProcessor glHolder
Global SWTJOGLProcessor__sinit% = 0
Global SWTJOGLProcessor__sv_instance% = 0
Function SWTJOGLProcessor__sget_instance%()
    SWTJOGLProcessor__clinit()
    Return SWTJOGLProcessor__sv_instance
    Return 0
End Function
Function SWTJOGLProcessor__sset_instance%(v%)
    SWTJOGLProcessor__clinit()
    SWTJOGLProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function SWTJOGLProcessor__clinit%()
    If (SWTJOGLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SWTJOGLProcessor__sinit = 1
    Object__clinit()
    SWTJOGLProcessor__sv_instance = SWTJOGLProcessor__new_0()
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__initFields%(this%)
    SWTJOGLProcessor__uset_glHolder(this, SWTJOGLProcessor_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SWTJOGLProcessor__initFields(this)
    Return 0
End Function
Function SWTJOGLProcessor__new_0%()
    Local this%
    SWTJOGLProcessor__clinit()
    this = jnew(jcid_SWTJOGLProcessor, jsize_SWTJOGLProcessor)
    SWTJOGLProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SWTJOGLProcessor__s_getInstance_0%()
    SWTJOGLProcessor__clinit()
    Return SWTJOGLProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_init_2__pOO%(this%, p_display%, p_comp%)
    Local l_display%, l_comp%
    l_display = p_display
    l_comp = p_comp
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_isHolderCreated_0%(this%)
    Return jgetf_isCreated(SWTJOGLProcessor__uget_glHolder(this))
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_setRenderer_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_isJOGL_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_createSurface_0%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_onSurfaceCreated_0%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_onSurfaceChangedForEvent_1__pO%(this%, p_event%)
    Local l_event%
    l_event = p_event
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_onSurfaceChanged_0%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_onSurfaceChangedWH_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_addListener_0%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_addListeners_1__pO%(this%, p_midlet%)
    Local l_midlet%
    l_midlet = p_midlet
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_run_0%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_clear_0%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_setCustom_3__pIID%(this%, p_width%, p_height%, p_ratio%)
    Local l_width%, l_height%, l_ratio%
    l_width = p_width
    l_height = p_height
    l_ratio = p_ratio
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_setRatioProcessor_1__pO%(this%, p_ratioProcessor%)
    Local l_ratioProcessor%
    l_ratioProcessor = p_ratioProcessor
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_charWidth_2__pOC%(this%, p_font%, p_ch%)
    Local l_font%, l_ch%
    l_font = p_font
    l_ch = p_ch
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_charsWidth_4__pOAII%(this%, p_font%, p_ch%, p_offset%, p_length%)
    Local l_font%, l_ch%, l_offset%, l_length%
    l_font = p_font
    l_ch = p_ch
    l_offset = p_offset
    l_length = p_length
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_stringWidth_2__pOS%(this%, p_font%, p_str%)
    Local l_font%, l_str%
    l_font = p_font
    l_str = p_str
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor__m_substringWidth_4__pOSII%(this%, p_font%, p_str%, p_offset%, p_len%)
    Local l_font%, l_str%, l_offset%, l_len%
    l_font = p_font
    l_str = p_str
    l_offset = p_offset
    l_len = p_len
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass SWTJOGLProcessor_1 extends GLHolder
; jfield SWTJOGLProcessor_1 jouter
; jouter SWTJOGLProcessor_1 SWTJOGLProcessor
Function SWTJOGLProcessor_1__clinit%()
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function SWTJOGLProcessor_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_SWTJOGLProcessor_1, jsize_SWTJOGLProcessor_1)
    SWTJOGLProcessor_1__uset_jouter(this, p_jouter)
    GLHolder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SWTJOGLProcessor_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SWTJOGLProcessor_1__m_run_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    Return 0
    Return 0
End Function

