; jpackage org.allbinary.game.displayable.canvas
; jclass DemoCanvasProgressUtil extends Object
Global DemoCanvasProgressUtil__sinit% = 0
Function DemoCanvasProgressUtil__clinit%()
    If (DemoCanvasProgressUtil__sinit <> 0) Then
        Return 0
    EndIf
    DemoCanvasProgressUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DemoCanvasProgressUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoCanvasProgressUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DemoCanvasProgressUtil__initFields(this)
    Return 0
End Function
Function DemoCanvasProgressUtil__new_0%()
    Local this%
    DemoCanvasProgressUtil__clinit()
    this = jnew(jcid_DemoCanvasProgressUtil, jsize_DemoCanvasProgressUtil)
    DemoCanvasProgressUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoCanvasProgressUtil__s_showProgress_1__pO%(p_demoCanvas%)
    Local l_demoCanvas%
    DemoCanvasProgressUtil__clinit()
    l_demoCanvas = p_demoCanvas
    DemoCanvasProgressUtil__s_showProgressOptionallyInTheBackground_2__hOZ__xDemoCanvas_boolean(l_demoCanvas, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvasProgressUtil__s_showProgressOptionallyInTheBackground_2__pOZ%(p_demoCanvas%, p_background%)
    Local l_demoCanvas%, l_background%, l_progressCanvas%, l_paintableArray%
    DemoCanvasProgressUtil__clinit()
    l_demoCanvas = p_demoCanvas
    l_background = p_background
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_startBackground_1__hZ(l_progressCanvas, l_background)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_paintableArray = jr_newArray(2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_paintableArray, 0, l_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_paintableArray, 1, jm_getDefaultPaintableInterface_0(l_demoCanvas))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDefaultPaintableInterface_1__hO__xPaintableComposite(l_demoCanvas, PaintableComposite__new_1(l_paintableArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaintableInterface_1__hU(l_demoCanvas, jm_getDefaultPaintableInterface_0(l_demoCanvas))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

