; jpackage org.allbinary.android
; jclass ViewSwapper extends Object
; jfield ViewSwapper rootViewId activity currentMainViewId mainViewArray topViewArray
Global ViewSwapper__sinit% = 0
Global ViewSwapper__sv_NULL_VIEW_ARRAY% = 0
Function ViewSwapper__sget_NULL_VIEW_ARRAY%()
    ViewSwapper__clinit()
    Return ViewSwapper__sv_NULL_VIEW_ARRAY
    Return 0
End Function
Function ViewSwapper__sset_NULL_VIEW_ARRAY%(v%)
    ViewSwapper__clinit()
    ViewSwapper__sv_NULL_VIEW_ARRAY = v
    Return v
    Return 0
End Function
Function ViewSwapper__clinit%()
    If (ViewSwapper__sinit <> 0) Then
        Return 0
    EndIf
    ViewSwapper__sinit = 1
    Object__clinit()
    ViewSwapper__sv_NULL_VIEW_ARRAY = jr_newArray(0)
    Return 0
    Return 0
End Function
Function ViewSwapper__initFields%(this%)
    ViewSwapper__uset_currentMainViewId(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewSwapper__uset_mainViewArray(this, ViewSwapper__sget_NULL_VIEW_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewSwapper__uset_topViewArray(this, ViewSwapper__sget_NULL_VIEW_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ViewSwapper__init_2%(this%, p_activity%, p_rootViewId%)
    Local l_activity%, l_rootViewId%
    l_activity = p_activity
    l_rootViewId = p_rootViewId
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewSwapper__initFields(this)
    ViewSwapper__uset_activity(this, l_activity)
    ViewSwapper__uset_rootViewId(this, l_rootViewId)
    Return 0
    Return 0
End Function
Function ViewSwapper__new_2%(p_activity%, p_rootViewId%)
    Local this%
    ViewSwapper__clinit()
    this = jnew(jcid_ViewSwapper, jsize_ViewSwapper)
    ViewSwapper__init_2(this, p_activity, p_rootViewId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewSwapper__m_setMainViews_1__pA%(this%, p_viewArray%)
    Local l_viewArray%
    l_viewArray = p_viewArray
    ViewSwapper__uset_mainViewArray(this, l_viewArray)
    Return 0
    Return 0
End Function
Function ViewSwapper__m_setTopViewArray_1__pA%(this%, p_topViewArray%)
    Local l_topViewArray%
    l_topViewArray = p_topViewArray
    ViewSwapper__uset_topViewArray(this, l_topViewArray)
    Return 0
    Return 0
End Function
Function ViewSwapper__m_setMainView_1__pI%(this%, p_id%)
    Local l_id%, l_viewGroup%, l_index%, jfirst_N66398%, jfirst_N66529%, jfirst_N66715%, jfirst_N66929%
    l_id = p_id
    l_viewGroup = jm_findViewById_1__hI(ViewSwapper__uget_activity(this), ViewSwapper__uget_rootViewId(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_id <> ViewSwapper__uget_currentMainViewId(this)) Then
        l_index = 0
        jfirst_N66398 = 1
        Repeat
            If (Not jfirst_N66398) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N66398 = 0
            If (Not (l_index < jr_alen(ViewSwapper__uget_topViewArray(this)))) Then
                Exit
            EndIf
            jm_removeView_1__hO(l_viewGroup, jr_aget(ViewSwapper__uget_topViewArray(this), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N66529 = 1
        Repeat
            If (Not jfirst_N66529) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N66529 = 0
            If (Not (l_index < jr_alen(ViewSwapper__uget_mainViewArray(this)))) Then
                Exit
            EndIf
            If (l_id <> jm_getId_0(jr_aget(ViewSwapper__uget_mainViewArray(this), l_index))) Then
                jm_removeView_1__hO(l_viewGroup, jr_aget(ViewSwapper__uget_mainViewArray(this), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N66715 = 1
        Repeat
            If (Not jfirst_N66715) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N66715 = 0
            If (Not (l_index < jr_alen(ViewSwapper__uget_mainViewArray(this)))) Then
                Exit
            EndIf
            If (l_id = jm_getId_0(jr_aget(ViewSwapper__uget_mainViewArray(this), l_index))) Then
                jm_addView_1__hO(l_viewGroup, jr_aget(ViewSwapper__uget_mainViewArray(this), l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                ViewSwapper__uset_currentMainViewId(this, l_id)
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N66929 = 1
        Repeat
            If (Not jfirst_N66929) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N66929 = 0
            If (Not (l_index < jr_alen(ViewSwapper__uget_topViewArray(this)))) Then
                Exit
            EndIf
            jm_addView_1__hO(l_viewGroup, jr_aget(ViewSwapper__uget_topViewArray(this), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

