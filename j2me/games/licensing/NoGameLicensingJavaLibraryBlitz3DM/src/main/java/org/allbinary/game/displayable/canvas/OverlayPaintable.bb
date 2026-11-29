; jpackage org.allbinary.game.displayable.canvas
; jclass OverlayPaintable extends InitUpdatePaintable
; jfield OverlayPaintable logUtil
Global OverlayPaintable__sinit% = 0
Function OverlayPaintable__clinit%()
    If (OverlayPaintable__sinit <> 0) Then
        Return 0
    EndIf
    OverlayPaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function OverlayPaintable__initFields%(this%)
    OverlayPaintable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OverlayPaintable__init_0%(this%)
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OverlayPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function OverlayPaintable__new_0%()
    Local this%
    OverlayPaintable__clinit()
    this = jnew(jcid_OverlayPaintable, jsize_OverlayPaintable)
    OverlayPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OverlayPaintable__m_update_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(OverlayPaintable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_UPDATE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OverlayPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

