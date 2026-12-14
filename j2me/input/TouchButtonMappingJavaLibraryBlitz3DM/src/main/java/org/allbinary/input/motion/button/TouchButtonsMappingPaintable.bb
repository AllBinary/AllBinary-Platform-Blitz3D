; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsMappingPaintable extends Paintable
; jfield TouchButtonsMappingPaintable logUtil foregroundColor paintableTable touchButtonLocationHelper
Global TouchButtonsMappingPaintable__sinit% = 0
Function TouchButtonsMappingPaintable__clinit%()
    If (TouchButtonsMappingPaintable__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsMappingPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonsMappingPaintable__initFields%(this%)
    TouchButtonsMappingPaintable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsMappingPaintable__uset_paintableTable(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsMappingPaintable__uset_touchButtonLocationHelper(this, TouchButtonLocationHelper__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsMappingPaintable__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsMappingPaintable__initFields(this)
    TouchButtonsMappingPaintable__uset_foregroundColor(this, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsMappingPaintable__new_1%(p_basicColor%)
    Local this%
    TouchButtonsMappingPaintable__clinit()
    this = jnew(jcid_TouchButtonsMappingPaintable, jsize_TouchButtonsMappingPaintable)
    TouchButtonsMappingPaintable__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsMappingPaintable__m_init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        TouchButtonsMappingPaintable__uset_paintableTable(this, jm_createPaintableTable_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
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
        jm_put_4__hSOSU(TouchButtonsMappingPaintable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_4b8e2cb570459553), l_e)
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
Function TouchButtonsMappingPaintable__m_createPaintableTable_0%(this%)
    Local l_totalColumns%, l_totalRows%, l_paintableTable%, l_cellPositionFactory%, l_commonButtons%
    Local l_index%, jfirst_N70404%, l_rowIndex%, jfirst_N70412%
    l_totalColumns = jm_getTotalColumns_0(TouchButtonsMappingPaintable__uget_touchButtonLocationHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalRows = jm_getTotalRows_0(TouchButtonsMappingPaintable__uget_touchButtonLocationHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_paintableTable = jr_newArray2(l_totalColumns, l_totalRows)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellPositionFactory = CellPositionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonButtons = CommonButtons__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_totalColumns - 1)
    jfirst_N70404 = 1
    Repeat
        If (Not jfirst_N70404) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N70404 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rowIndex = (l_totalRows - 1)
        jfirst_N70412 = 1
        Repeat
            If (Not jfirst_N70412) Then
                l_rowIndex = (l_rowIndex - 1)
            EndIf
            jfirst_N70412 = 0
            If (Not (l_rowIndex >= 0)) Then
                Exit
            EndIf
            jr_aset(jr_aget(TouchButtonsMappingPaintable__uget_paintableTable(this), l_index), l_rowIndex, TouchButton__s_createButton_6__hUUUUII(jgetf_NONE(BasicTouchInputFactory__s_getInstance_0()), TouchButtonBlankResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jm_getInstanceColRow_2__hII(l_cellPositionFactory, l_index, l_rowIndex), jm_getColumnsRemainderHalf_0(TouchButtonsMappingPaintable__uget_touchButtonLocationHelper(this)), jm_getRowsRemainderHalf_0(TouchButtonsMappingPaintable__uget_touchButtonLocationHelper(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_paintableTable
    Return 0
    Return 0
End Function
Function TouchButtonsMappingPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_totalColumns%, l_totalRows%, l_index%, jfirst_N70909%, l_rowIndex%
    Local jfirst_N70917%
    l_graphics = p_graphics
    l_totalColumns = jm_getTotalColumns_0(TouchButtonsMappingPaintable__uget_touchButtonLocationHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalRows = jm_getTotalRows_0(TouchButtonsMappingPaintable__uget_touchButtonLocationHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_totalColumns - 1)
    jfirst_N70909 = 1
    Repeat
        If (Not jfirst_N70909) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N70909 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rowIndex = (l_totalRows - 1)
        jfirst_N70917 = 1
        Repeat
            If (Not jfirst_N70917) Then
                l_rowIndex = (l_rowIndex - 1)
            EndIf
            jfirst_N70917 = 0
            If (Not (l_rowIndex >= 0)) Then
                Exit
            EndIf
            jm_paint_1__hO__xGraphics(jr_aget(jr_aget(TouchButtonsMappingPaintable__uget_paintableTable(this), l_index), l_rowIndex), l_graphics)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4b8e2cb570459553 "updateRectangle"

