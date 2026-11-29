; jpackage org.allbinary.game.displayable.canvas
; jclass BufferedGameCanvasPaintHelper extends ProcessPaintable
; jfield BufferedGameCanvasPaintHelper gameCanvas offScreenImage previousImage circularIndexUtil drawCircularIndexUtil anchor
Global BufferedGameCanvasPaintHelper__sinit% = 0
Global BufferedGameCanvasPaintHelper__sv_MAX_IMAGES% = 0
Function BufferedGameCanvasPaintHelper__sget_MAX_IMAGES%()
    BufferedGameCanvasPaintHelper__clinit()
    Return BufferedGameCanvasPaintHelper__sv_MAX_IMAGES
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__sset_MAX_IMAGES%(v%)
    BufferedGameCanvasPaintHelper__clinit()
    BufferedGameCanvasPaintHelper__sv_MAX_IMAGES = v
    Return v
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__clinit%()
    If (BufferedGameCanvasPaintHelper__sinit <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__sinit = 1
    ProcessPaintable__clinit()
    BufferedGameCanvasPaintHelper__sv_MAX_IMAGES = 4
    Return 0
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__initFields%(this%)
    BufferedGameCanvasPaintHelper__uset_gameCanvas(this, NullCanvas__sget_NULL_CANVAS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__uset_offScreenImage(this, jr_newArray(BufferedGameCanvasPaintHelper__sget_MAX_IMAGES()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__uset_previousImage(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(BufferedGameCanvasPaintHelper__sget_MAX_IMAGES()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__uset_drawCircularIndexUtil(this, CircularIndexUtil__s_createInstanceAt_2__hII((BufferedGameCanvasPaintHelper__sget_MAX_IMAGES() - 1), BufferedGameCanvasPaintHelper__sget_MAX_IMAGES()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    ProcessPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedGameCanvasPaintHelper__initFields(this)
    jthrow(Exception__new_1(jr_str(jls_a08b284f60196a9e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__new_1%(p_gameCanvas%)
    Local this%
    BufferedGameCanvasPaintHelper__clinit()
    this = jnew(jcid_BufferedGameCanvasPaintHelper, jsize_BufferedGameCanvasPaintHelper)
    BufferedGameCanvasPaintHelper__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__m_process_0%(this%)
    Local l_myCanvas%
    l_myCanvas = (BufferedGameCanvasPaintHelper__uget_gameCanvas(this))
    jm_draw_1__hU(l_myCanvas, jm_getGraphics_0(jr_aget(BufferedGameCanvasPaintHelper__uget_offScreenImage(this), jm_getIndex_0(BufferedGameCanvasPaintHelper__uget_circularIndexUtil(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(BufferedGameCanvasPaintHelper__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(BufferedGameCanvasPaintHelper__uget_drawCircularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedGameCanvasPaintHelper__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BufferedGameCanvasPaintHelper__uset_previousImage(this, jr_aget(BufferedGameCanvasPaintHelper__uget_offScreenImage(this), jm_getIndex_0(BufferedGameCanvasPaintHelper__uget_drawCircularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_4__hOIII(l_graphics, BufferedGameCanvasPaintHelper__uget_previousImage(this), 0, 0, BufferedGameCanvasPaintHelper__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a08b284f60196a9e "No Longer Used"

