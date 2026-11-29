; jpackage org.allbinary.game
; jclass BasicGameInfoFactory extends Object
; jfield BasicGameInfoFactory currentReleaseIndex currentDestroyIndex total
Global BasicGameInfoFactory__sinit% = 0
Global BasicGameInfoFactory__sv_SINGLETON% = 0
Function BasicGameInfoFactory__sget_SINGLETON%()
    BasicGameInfoFactory__clinit()
    Return BasicGameInfoFactory__sv_SINGLETON
    Return 0
End Function
Function BasicGameInfoFactory__sset_SINGLETON%(v%)
    BasicGameInfoFactory__clinit()
    BasicGameInfoFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function BasicGameInfoFactory__clinit%()
    If (BasicGameInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGameInfoFactory__sinit = 1
    Object__clinit()
    BasicGameInfoFactory__sv_SINGLETON = BasicGameInfoFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicGameInfoFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGameInfoFactory__s_getInstance_0%()
    BasicGameInfoFactory__clinit()
    Return BasicGameInfoFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function BasicGameInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameInfoFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGameInfoFactory__new_0%()
    Local this%
    BasicGameInfoFactory__clinit()
    this = jnew(jcid_BasicGameInfoFactory, jsize_BasicGameInfoFactory)
    BasicGameInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGameInfoFactory__m_init_1__pI%(this%, p_total%)
    Local l_total%
    l_total = p_total
    BasicGameInfoFactory__uset_currentReleaseIndex(this, 0)
    BasicGameInfoFactory__uset_currentDestroyIndex(this, 0)
    BasicGameInfoFactory__uset_total(this, l_total)
    Return 0
    Return 0
End Function
Function BasicGameInfoFactory__m_isPeaked_0%(this%)
    If (BasicGameInfoFactory__uget_currentDestroyIndex(this) >= BasicGameInfoFactory__uget_total(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameInfoFactory__m_howManyLeft_0%(this%)
    Return (BasicGameInfoFactory__uget_total(this) - BasicGameInfoFactory__uget_currentDestroyIndex(this))
    Return 0
    Return 0
End Function

