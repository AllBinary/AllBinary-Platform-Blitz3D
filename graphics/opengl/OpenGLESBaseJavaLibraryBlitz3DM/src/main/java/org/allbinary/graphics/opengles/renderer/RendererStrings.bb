; jpackage org.allbinary.graphics.opengles.renderer
; jclass RendererStrings extends Object
; jfield RendererStrings ON_SURFACE_CREATED ON_SURFACE_CHANGED ON_DRAW_FRAME ON_DRAW_FRAME_THREED ON_DRAW_FRAME_2D
Global RendererStrings__sinit% = 0
Global RendererStrings__sv_instance% = 0
Function RendererStrings__sget_instance%()
    RendererStrings__clinit()
    Return RendererStrings__sv_instance
    Return 0
End Function
Function RendererStrings__sset_instance%(v%)
    RendererStrings__clinit()
    RendererStrings__sv_instance = v
    Return v
    Return 0
End Function
Function RendererStrings__clinit%()
    If (RendererStrings__sinit <> 0) Then
        Return 0
    EndIf
    RendererStrings__sinit = 1
    Object__clinit()
    RendererStrings__sv_instance = RendererStrings__new_0()
    Return 0
    Return 0
End Function
Function RendererStrings__initFields%(this%)
    RendererStrings__uset_ON_SURFACE_CREATED(this, jr_str(jls_7213e8c047965961))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RendererStrings__uset_ON_SURFACE_CHANGED(this, jr_str(jls_baedd7a09938e5df))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RendererStrings__uset_ON_DRAW_FRAME(this, jr_str(jls_4fcab1bc542c3578))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RendererStrings__uset_ON_DRAW_FRAME_THREED(this, jr_str(jls_90a75a4b54399283))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RendererStrings__uset_ON_DRAW_FRAME_2D(this, jr_str(jls_2062db7253f3f9c1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RendererStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RendererStrings__initFields(this)
    Return 0
End Function
Function RendererStrings__new_0%()
    Local this%
    RendererStrings__clinit()
    this = jnew(jcid_RendererStrings, jsize_RendererStrings)
    RendererStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RendererStrings__s_getInstance_0%()
    RendererStrings__clinit()
    Return RendererStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_2062db7253f3f9c1 "onDrawFrame2d"
; jstr jls_4fcab1bc542c3578 "onDrawFrame"
; jstr jls_7213e8c047965961 "onSurfaceCreated"
; jstr jls_90a75a4b54399283 "onDrawFrameThreed"
; jstr jls_baedd7a09938e5df "onSurfaceChanged"

