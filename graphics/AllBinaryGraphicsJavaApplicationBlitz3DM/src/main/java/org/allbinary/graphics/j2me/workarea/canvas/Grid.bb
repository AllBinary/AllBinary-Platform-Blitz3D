; jpackage org.allbinary.graphics.j2me.workarea.canvas
; jclass Grid extends Object
; jfield Grid grid isGridOn isGridPossible zoom isChanged
Global Grid__sinit% = 0
Function Grid__clinit%()
    If (Grid__sinit <> 0) Then
        Return 0
    EndIf
    Grid__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Grid__initFields%(this%)
    Grid__uset_isGridOn(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Grid__uset_isGridPossible(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Grid__uset_zoom(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Grid__uset_isChanged(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Grid__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Grid__initFields(this)
    Return 0
    Return 0
End Function
Function Grid__new_0%()
    Local this%
    Grid__clinit()
    this = jnew(jcid_Grid, jsize_Grid)
    Grid__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Grid__init_1%(this%, p_grid%)
    Local l_grid%
    l_grid = p_grid
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Grid__initFields(this)
    Grid__uset_grid(this, jgetf_grid(l_grid))
    jm_showGrid_1__hU(this, jgetf_isGridOn(l_grid))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Grid__uset_isGridPossible(this, jgetf_isGridPossible(l_grid))
    jm_setZoom_1__hI(this, jm_getZoom_0(l_grid))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Grid__new_1%(p_grid%)
    Local this%
    Grid__clinit()
    this = jnew(jcid_Grid, jsize_Grid)
    Grid__init_1(this, p_grid)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Grid__m_isGridOn_0%(this%)
    Return Grid__uget_isGridOn(this)
    Return 0
    Return 0
End Function
Function Grid__m_isGridPossible_0%(this%)
    Return Grid__uget_isGridPossible(this)
    Return 0
    Return 0
End Function
Function Grid__m_getGrid_0%(this%)
    Return Grid__uget_grid(this)
    Return 0
    Return 0
End Function
Function Grid__m_getZoom_0%(this%)
    Return Grid__uget_zoom(this)
    Return 0
    Return 0
End Function
Function Grid__m_showGrid_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Grid__uset_isGridOn(this, l_value)
    Return 0
    Return 0
End Function
Function Grid__m_setZoom_1__pI%(this%, p_zoom%)
    Local l_zoom%
    l_zoom = p_zoom
    Grid__uset_zoom(this, l_zoom)
    If (Grid__uget_zoom(this) < 1) Then
        l_zoom = 1
    EndIf
    Grid__uset_isChanged(this, 1)
    Return 0
    Return 0
End Function

