; jpackage org.allbinary.game.resource
; jclass ResourceLoadingLevelFactory extends Object
; jfield ResourceLoadingLevelFactory LOAD_EARLY LOAD_TOUCH LOAD_GAME LEVEL MAX_LEVEL LOAD_ALL RESOURCE_LOADING_LEVEL_ARRAY
Global ResourceLoadingLevelFactory__sinit% = 0
Global ResourceLoadingLevelFactory__sv_instance% = 0
Function ResourceLoadingLevelFactory__sget_instance%()
    ResourceLoadingLevelFactory__clinit()
    Return ResourceLoadingLevelFactory__sv_instance
    Return 0
End Function
Function ResourceLoadingLevelFactory__sset_instance%(v%)
    ResourceLoadingLevelFactory__clinit()
    ResourceLoadingLevelFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ResourceLoadingLevelFactory__clinit%()
    If (ResourceLoadingLevelFactory__sinit <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevelFactory__sinit = 1
    Object__clinit()
    ResourceLoadingLevelFactory__sv_instance = ResourceLoadingLevelFactory__new_0()
    Return 0
    Return 0
End Function
Function ResourceLoadingLevelFactory__initFields%(this%)
    Local jt_0%, jt_1%
    ResourceLoadingLevelFactory__uset_LOAD_EARLY(this, ResourceLoadingLevel__new_2(jr_str(jls_280150908bf6c259), Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevelFactory__uset_LOAD_TOUCH(this, ResourceLoadingLevel__new_2(jr_str(jls_caa58725d8baf4c4), (Integer__sget_MAX_VALUE() - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevelFactory__uset_LOAD_GAME(this, ResourceLoadingLevel__new_2(jr_str(jls_1c65c5c9e0040e26), (Integer__sget_MAX_VALUE() - 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevelFactory__uset_LEVEL(this, ResourceLoadingLevel__new_2(jr_str(jls_a0db49ba470c1c9a), (Integer__sget_MAX_VALUE() - 99)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevelFactory__uset_MAX_LEVEL(this, ResourceLoadingLevel__new_2(jr_str(jls_571df67815f4d819), (Integer__sget_MAX_VALUE() - 100)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevelFactory__uset_LOAD_ALL(this, ResourceLoadingLevel__new_2(jr_str(jls_e256a1015790e22d), ($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, ResourceLoadingLevelFactory__uget_LOAD_ALL(this))
    jr_aput(jt_0, 1, ResourceLoadingLevelFactory__uget_MAX_LEVEL(this))
    jr_aput(jt_0, 2, ResourceLoadingLevelFactory__uget_LEVEL(this))
    jr_aput(jt_0, 3, ResourceLoadingLevelFactory__uget_LOAD_GAME(this))
    jr_aput(jt_0, 4, ResourceLoadingLevelFactory__uget_LOAD_TOUCH(this))
    jr_aput(jt_0, 5, ResourceLoadingLevelFactory__uget_LOAD_EARLY(this))
    ResourceLoadingLevelFactory__uset_RESOURCE_LOADING_LEVEL_ARRAY(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResourceLoadingLevelFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ResourceLoadingLevelFactory__initFields(this)
    Return 0
End Function
Function ResourceLoadingLevelFactory__new_0%()
    Local this%
    ResourceLoadingLevelFactory__clinit()
    this = jnew(jcid_ResourceLoadingLevelFactory, jsize_ResourceLoadingLevelFactory)
    ResourceLoadingLevelFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResourceLoadingLevelFactory__s_getInstance_0%()
    ResourceLoadingLevelFactory__clinit()
    Return ResourceLoadingLevelFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ResourceLoadingLevelFactory__m_getLevelString_1__pI%(this%, p_level%)
    Local l_level%, l_index%, jfirst_N66737%
    l_level = p_level
    l_index = 0
    jfirst_N66737 = 1
    Repeat
        If (Not jfirst_N66737) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66737 = 0
        If (Not (l_index < jr_alen(ResourceLoadingLevelFactory__uget_RESOURCE_LOADING_LEVEL_ARRAY(this)))) Then
            Exit
        EndIf
        If (l_level = jm_getLevel_0(jr_aget(ResourceLoadingLevelFactory__uget_RESOURCE_LOADING_LEVEL_ARRAY(this), l_index))) Then
            Return jm_getName_0(jr_aget(ResourceLoadingLevelFactory__uget_RESOURCE_LOADING_LEVEL_ARRAY(this), l_index))
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_strOfLong(l_level)
    Return 0
    Return 0
End Function
; jstr jls_1c65c5c9e0040e26 "Load Game"
; jstr jls_280150908bf6c259 "Load Early"
; jstr jls_571df67815f4d819 "Max Level"
; jstr jls_a0db49ba470c1c9a "Level"
; jstr jls_caa58725d8baf4c4 "Load Touch"
; jstr jls_e256a1015790e22d "Load All"

