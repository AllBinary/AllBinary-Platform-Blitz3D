; jpackage org.allbinary.game.score
; jclass Scoreable extends Object implements ScoreableInterface
; jfield Scoreable points
Global Scoreable__sinit% = 0
Global Scoreable__sv_ID% = 0
Function Scoreable__sget_ID%()
    Scoreable__clinit()
    Return Scoreable__sv_ID
    Return 0
End Function
Function Scoreable__sset_ID%(v%)
    Scoreable__clinit()
    Scoreable__sv_ID = v
    Return v
    Return 0
End Function
Function Scoreable__clinit%()
    If (Scoreable__sinit <> 0) Then
        Return 0
    EndIf
    Scoreable__sinit = 1
    Object__clinit()
    Scoreable__sv_ID = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 3)
    Return 0
    Return 0
End Function
Function Scoreable__initFields%(this%)
    Return 0
    Return 0
End Function
Function Scoreable__init_1%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Scoreable__initFields(this)
    Scoreable__uset_points(this, l_points)
    Return 0
    Return 0
End Function
Function Scoreable__new_1%(p_points%)
    Local this%
    Scoreable__clinit()
    this = jnew(jcid_Scoreable, jsize_Scoreable)
    Scoreable__init_1(this, p_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Scoreable__m_addPoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Scoreable__uset_points(this, (Scoreable__uget_points(this) + l_points))
    Return 0
    Return 0
End Function
Function Scoreable__m_removePoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Scoreable__uset_points(this, (Scoreable__uget_points(this) - l_points))
    Return 0
    Return 0
End Function
Function Scoreable__m_setPoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Scoreable__uset_points(this, l_points)
    Return 0
    Return 0
End Function
Function Scoreable__m_getPoints_0%(this%)
    Return Scoreable__uget_points(this)
    Return 0
    Return 0
End Function

