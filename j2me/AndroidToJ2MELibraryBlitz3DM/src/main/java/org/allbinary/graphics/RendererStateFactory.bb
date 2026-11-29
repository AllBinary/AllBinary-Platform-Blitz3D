; jpackage org.allbinary.graphics
; jclass RendererStateFactory extends Object
; jfield RendererStateFactory loaded surfaceChanged
Global RendererStateFactory__sinit% = 0
Global RendererStateFactory__sv_instance% = 0
Function RendererStateFactory__sget_instance%()
    RendererStateFactory__clinit()
    Return RendererStateFactory__sv_instance
    Return 0
End Function
Function RendererStateFactory__sset_instance%(v%)
    RendererStateFactory__clinit()
    RendererStateFactory__sv_instance = v
    Return v
    Return 0
End Function
Function RendererStateFactory__clinit%()
    If (RendererStateFactory__sinit <> 0) Then
        Return 0
    EndIf
    RendererStateFactory__sinit = 1
    Object__clinit()
    RendererStateFactory__sv_instance = RendererStateFactory__new_0()
    Return 0
    Return 0
End Function
Function RendererStateFactory__initFields%(this%)
    RendererStateFactory__uset_loaded(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RendererStateFactory__uset_surfaceChanged(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RendererStateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RendererStateFactory__initFields(this)
    Return 0
End Function
Function RendererStateFactory__new_0%()
    Local this%
    RendererStateFactory__clinit()
    this = jnew(jcid_RendererStateFactory, jsize_RendererStateFactory)
    RendererStateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RendererStateFactory__s_getInstance_0%()
    RendererStateFactory__clinit()
    Return RendererStateFactory__sget_instance()
    Return 0
    Return 0
End Function
Function RendererStateFactory__m_setLoaded_1__pZ%(this%, p_loaded%)
    Local l_loaded%
    l_loaded = p_loaded
    RendererStateFactory__uset_loaded(this, l_loaded)
    Return 0
    Return 0
End Function
Function RendererStateFactory__m_isLoaded_0%(this%)
    Return RendererStateFactory__uget_loaded(this)
    Return 0
    Return 0
End Function
Function RendererStateFactory__m_setSurfaceChanged_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    RendererStateFactory__uset_surfaceChanged(this, l_initialized)
    Return 0
    Return 0
End Function
Function RendererStateFactory__m_isSurfaceChanged_0%(this%)
    Return RendererStateFactory__uget_surfaceChanged(this)
    Return 0
    Return 0
End Function

