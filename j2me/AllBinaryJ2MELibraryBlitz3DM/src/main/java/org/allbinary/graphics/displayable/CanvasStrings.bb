; jpackage org.allbinary.graphics.displayable
; jclass CanvasStrings extends Object
; jfield CanvasStrings CONSTRUCTOR PAUSE UN_PAUSE SET_FULL_SCREEN_MODE SIZE_CHANGED SCALED_IMAGES PAINT ON_DISPLAY_CHANGE_EVENT UPDATE_MEASUREMENT FD_WIDTH FD_HEIGHT EMPTY_CHILD_NAME_LIST ABOUT OPTIONS FONT_ATLAS OBJ_MODEL MD2_MODEL _PNG
Global CanvasStrings__sinit% = 0
Global CanvasStrings__sv_instance% = 0
Function CanvasStrings__sget_instance%()
    CanvasStrings__clinit()
    Return CanvasStrings__sv_instance
    Return 0
End Function
Function CanvasStrings__sset_instance%(v%)
    CanvasStrings__clinit()
    CanvasStrings__sv_instance = v
    Return v
    Return 0
End Function
Function CanvasStrings__clinit%()
    If (CanvasStrings__sinit <> 0) Then
        Return 0
    EndIf
    CanvasStrings__sinit = 1
    Object__clinit()
    CanvasStrings__sv_instance = CanvasStrings__new_0()
    Return 0
    Return 0
End Function
Function CanvasStrings__initFields%(this%)
    CanvasStrings__uset_CONSTRUCTOR(this, jr_str(jls_add33b41019e2962))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_PAUSE(this, jr_str(jls_7a9bd00709297331))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_UN_PAUSE(this, jr_str(jls_729c2c3948d01153))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_SET_FULL_SCREEN_MODE(this, jr_str(jls_97b2e370be2c77b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_SIZE_CHANGED(this, jr_str(jls_426375be8225c1f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_SCALED_IMAGES(this, jr_str(jls_fb5673bbdd6d37e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_PAINT(this, jr_str(jls_c1940aeeb9693a02))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_ON_DISPLAY_CHANGE_EVENT(this, jr_str(jls_4252a580c3e308b5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_UPDATE_MEASUREMENT(this, jr_str(jls_69555581ba39984d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_FD_WIDTH(this, jr_str(jls_64c4f612233fe0cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_FD_HEIGHT(this, jr_str(jls_5f5b315da4bfc3e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_EMPTY_CHILD_NAME_LIST(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_ABOUT(this, jr_str(jls_8f7f4c1ce7a4f933))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_OPTIONS(this, jr_str(jls_dae8ace18bdcbcc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_FONT_ATLAS(this, jr_str(jls_703112f3ae440631))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_OBJ_MODEL(this, jr_str(jls_be08bd4db6e3f923))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset_MD2_MODEL(this, jr_str(jls_347d6526eea22b28))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasStrings__uset__PNG(this, jr_str(jls_6446d860dbbfe540))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CanvasStrings__initFields(this)
    Return 0
End Function
Function CanvasStrings__new_0%()
    Local this%
    CanvasStrings__clinit()
    this = jnew(jcid_CanvasStrings, jsize_CanvasStrings)
    CanvasStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasStrings__s_getInstance_0%()
    CanvasStrings__clinit()
    Return CanvasStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_347d6526eea22b28 "_md2"
; jstr jls_4252a580c3e308b5 "onDisplayChangeEvent"
; jstr jls_426375be8225c1f7 "sizeChanged"
; jstr jls_5f5b315da4bfc3e2 " font/display height: "
; jstr jls_6446d860dbbfe540 ".png"
; jstr jls_64c4f612233fe0cf " font/display width: "
; jstr jls_69555581ba39984d "updateMeasurement"
; jstr jls_703112f3ae440631 "/font.png"
; jstr jls_729c2c3948d01153 "MyCanvas::unPause"
; jstr jls_7a9bd00709297331 "MyCanvas::pause"
; jstr jls_8f7f4c1ce7a4f933 "About"
; jstr jls_97b2e370be2c77b4 "setFullScreenMode"
; jstr jls_add33b41019e2962 "MyCanvas::MyCanvas"
; jstr jls_be08bd4db6e3f923 "_obj"
; jstr jls_c1940aeeb9693a02 "paint"
; jstr jls_dae8ace18bdcbcc6 "Options"
; jstr jls_fb5673bbdd6d37e6 "scaledImages"

