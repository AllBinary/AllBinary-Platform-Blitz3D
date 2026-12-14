; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsPaintable extends Paintable
; jfield TouchButtonsPaintable foregroundBasicColor foregroundColor basicSetColorUtil touchButtonFactory
Global TouchButtonsPaintable__sinit% = 0
Function TouchButtonsPaintable__clinit%()
    If (TouchButtonsPaintable__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonsPaintable__initFields%(this%)
    TouchButtonsPaintable__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintable__uset_touchButtonFactory(this, TouchButtonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsPaintable__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintable__initFields(this)
    TouchButtonsPaintable__uset_foregroundBasicColor(this, l_basicColor)
    TouchButtonsPaintable__uset_foregroundColor(this, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsPaintable__new_1%(p_basicColor%)
    Local this%
    TouchButtonsPaintable__clinit()
    this = jnew(jcid_TouchButtonsPaintable, jsize_TouchButtonsPaintable)
    TouchButtonsPaintable__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_list%, l_touchButton%, l_index%, jfirst_N68982%, jfirst_N69141%
    l_graphics = p_graphics
    l_list = jm_getList_0(TouchButtonsPaintable__uget_touchButtonFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP3_3__hOOI(TouchButtonsPaintable__uget_basicSetColorUtil(this), l_graphics, TouchButtonsPaintable__uget_foregroundBasicColor(this), TouchButtonsPaintable__uget_foregroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButton = 0
    l_index = jm_size_0(l_list)
    jfirst_N68982 = 1
    Repeat
        jfirst_N68982 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_touchButton = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_paint_1__hO__xGraphics(l_touchButton, l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_size_0(l_list)
    jfirst_N69141 = 1
    Repeat
        jfirst_N69141 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_touchButton = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_paintHint_1__hO__xGraphics(l_touchButton, l_graphics)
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

