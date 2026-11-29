; jpackage org.allbinary.game.input
; jclass PCKeyFactory extends Object
; jfield PCKeyFactory keyEventWrapper UNKNOWN ENTER _A _B _C _D _E _F _G _H _I _J _K _L _M _N _O _P _Q _R _S _T _U _V _W _X _Y _Z a b c d e f g h i j k l m n o p q r s t u v w x y z ZERO ONE TWO THREE FOUR FIVE SIX SEVEN EIGHT NINE DPAD_UP DPAD_DOWN DPAD_LEFT DPAD_RIGHT DPAD_UP2 DPAD_DOWN2 DPAD_LEFT2 DPAD_RIGHT2 COMMA SPACE DEL STAR QUESTION PERIOD ESCAPE BACK_SPACE
Global PCKeyFactory__sinit% = 0
Global PCKeyFactory__sv_SINGLETON% = 0
Function PCKeyFactory__sget_SINGLETON%()
    PCKeyFactory__clinit()
    Return PCKeyFactory__sv_SINGLETON
    Return 0
End Function
Function PCKeyFactory__sset_SINGLETON%(v%)
    PCKeyFactory__clinit()
    PCKeyFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PCKeyFactory__clinit%()
    If (PCKeyFactory__sinit <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__sinit = 1
    Object__clinit()
    PCKeyFactory__sv_SINGLETON = PCKeyFactory__new_0()
    Return 0
    Return 0
End Function
Function PCKeyFactory__initFields%(this%)
    PCKeyFactory__uset_keyEventWrapper(this, ABKeyEventWrapper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_UNKNOWN(this, PCGameKey__new_2(jgetf_VK_UNDEFINED(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_696b031073e74bf2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_ENTER(this, PCGameKey__new_2(5, jr_str(jls_f1851d5600eae616)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__A(this, PCGameKey__new_2(jgetf_VK_A(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_7fc56270e7a70fa8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__B(this, PCGameKey__new_2(jgetf_VK_B(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_9d5ed678fe57bcca)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__C(this, PCGameKey__new_2(jgetf_VK_C(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_0d61f8370cad1d41)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__D(this, PCGameKey__new_2(jgetf_VK_D(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_f623e75af30e62bb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__E(this, PCGameKey__new_2(jgetf_VK_E(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_3a3ea00cfc35332c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__F(this, PCGameKey__new_2(jgetf_VK_F(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_800618943025315f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__G(this, PCGameKey__new_2(jgetf_VK_G(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_dfcf28d0734569a6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__H(this, PCGameKey__new_2(jgetf_VK_H(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_c1d9f50f86825a1a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__I(this, PCGameKey__new_2(jgetf_VK_I(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_dd7536794b63bf90)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__J(this, PCGameKey__new_2(jgetf_VK_J(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_ff44570aca824191)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__K(this, PCGameKey__new_2(jgetf_VK_K(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_a5f3c6a11b03839d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__L(this, PCGameKey__new_2(jgetf_VK_L(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_d20caec3b48a1eef)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__M(this, PCGameKey__new_2(jgetf_VK_M(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_69691c7bdcc3ce6d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__N(this, PCGameKey__new_2(jgetf_VK_N(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_8d9c307cb7f3c4a3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__O(this, PCGameKey__new_2(jgetf_VK_O(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_f186217753c37b9b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__P(this, PCGameKey__new_2(jgetf_VK_P(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_44c29edb103a2872)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__Q(this, PCGameKey__new_2(jgetf_VK_Q(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_f09564c9ca56850d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__R(this, PCGameKey__new_2(jgetf_VK_R(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_e1e1d3d40573127e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__S(this, PCGameKey__new_2(jgetf_VK_S(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_5dbc98dcc983a707)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__T(this, PCGameKey__new_2(jgetf_VK_T(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_b9ece18c950afbfa)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__U(this, PCGameKey__new_2(jgetf_VK_U(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_4c614360da93c0a0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__V(this, PCGameKey__new_2(jgetf_VK_V(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_5206560a306a2e08)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__W(this, PCGameKey__new_2(jgetf_VK_W(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_61e9c06ea9a85a50)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__X(this, PCGameKey__new_2(jgetf_VK_X(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_02129bb861061d1a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__Y(this, PCGameKey__new_2(jgetf_VK_Y(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_57cec4137b614c87)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset__Z(this, PCGameKey__new_2(jgetf_VK_Z(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_21c2e59531c87101)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_a(this, PCGameKey__new_2(97, jr_str(jls_0cc175b9c0f1b6a8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_b(this, PCGameKey__new_2(98, jr_str(jls_92eb5ffee6ae2fec)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_c(this, PCGameKey__new_2(99, jr_str(jls_4a8a08f09d37b737)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_d(this, PCGameKey__new_2(100, jr_str(jls_8277e0910d750195)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_e(this, PCGameKey__new_2(101, jr_str(jls_e1671797c52e15f7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_f(this, PCGameKey__new_2(102, jr_str(jls_8fa14cdd754f91cc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_g(this, PCGameKey__new_2(103, jr_str(jls_b2f5ff47436671b6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_h(this, PCGameKey__new_2(104, jr_str(jls_2510c39011c5be70)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_i(this, PCGameKey__new_2(105, jr_str(jls_865c0c0b4ab0e063)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_j(this, PCGameKey__new_2(106, jr_str(jls_363b122c528f54df)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_k(this, PCGameKey__new_2(107, jr_str(jls_8ce4b16b22b58894)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_l(this, PCGameKey__new_2(108, jr_str(jls_2db95e8e1a9267b7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_m(this, PCGameKey__new_2(109, jr_str(jls_6f8f57715090da26)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_n(this, PCGameKey__new_2(110, jr_str(jls_7b8b965ad4bca0e4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_o(this, PCGameKey__new_2(111, jr_str(jls_d95679752134a2d9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_p(this, PCGameKey__new_2(112, jr_str(jls_83878c9117133890)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_q(this, PCGameKey__new_2(113, jr_str(jls_7694f4a66316e53c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_r(this, PCGameKey__new_2(114, jr_str(jls_4b43b0aee35624cd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_s(this, PCGameKey__new_2(115, jr_str(jls_03c7c0ace395d801)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_t(this, PCGameKey__new_2(116, jr_str(jls_e358efa489f58062)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_u(this, PCGameKey__new_2(117, jr_str(jls_7b774effe4a349c6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_v(this, PCGameKey__new_2(118, jr_str(jls_9e3669d19b675bd5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_w(this, PCGameKey__new_2(119, jr_str(jls_f1290186a5d0b1ce)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_x(this, PCGameKey__new_2(120, jgetf_X(PositionStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_y(this, PCGameKey__new_2(121, jgetf_Y(PositionStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_z(this, PCGameKey__new_2(122, jr_str(jls_fbade9e36a3f36d3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_ZERO(this, PCGameKey__new_2(jgetf_VK_0(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_ONE(this, PCGameKey__new_2(jgetf_VK_1(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_ONE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_TWO(this, PCGameKey__new_2(jgetf_VK_2(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_TWO(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_THREE(this, PCGameKey__new_2(jgetf_VK_3(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_THREE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_FOUR(this, PCGameKey__new_2(jgetf_VK_4(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_FOUR(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_FIVE(this, PCGameKey__new_2(jgetf_VK_5(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_FIVE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_SIX(this, PCGameKey__new_2(jgetf_VK_6(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_SIX(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_SEVEN(this, PCGameKey__new_2(jgetf_VK_7(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_SEVEN(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_EIGHT(this, PCGameKey__new_2(jgetf_VK_8(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_EIGHT(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_NINE(this, PCGameKey__new_2(jgetf_VK_9(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_NINE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_UP(this, PCGameKey__new_2(jgetf_VK_UP(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_UP(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_DOWN(this, PCGameKey__new_2(jgetf_VK_DOWN(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_DOWN(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_LEFT(this, PCGameKey__new_2(jgetf_VK_LEFT(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_LEFT(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_RIGHT(this, PCGameKey__new_2(jgetf_VK_RIGHT(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_RIGHT(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_UP2(this, PCKeyFactory__uget_DPAD_UP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_DOWN2(this, PCKeyFactory__uget_DPAD_DOWN(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_LEFT2(this, PCKeyFactory__uget_DPAD_LEFT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DPAD_RIGHT2(this, PCKeyFactory__uget_DPAD_RIGHT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_COMMA(this, PCGameKey__new_2(jgetf_VK_COMMA(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_4d9b3e9fc12849d0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_SPACE(this, PCGameKey__new_2(jgetf_VK_SPACE(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_6506ae39fdca9845)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_DEL(this, PCGameKey__new_2(jgetf_VK_DELETE(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_2bbe23c0e8b3f638)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_STAR(this, PCGameKey__new_2(42, jgetf_STAR(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_QUESTION(this, PCGameKey__new_2(47, jr_str(jls_d1457b72c3fb323a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_PERIOD(this, PCGameKey__new_2(jgetf_VK_PERIOD(PCKeyFactory__uget_keyEventWrapper(this)), jgetf_PERIOD(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_ESCAPE(this, PCGameKey__new_2(jgetf_VK_ESCAPE(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_91f4253ca587ca8a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCKeyFactory__uset_BACK_SPACE(this, PCGameKey__new_2(jgetf_VK_BACK_SPACE(PCKeyFactory__uget_keyEventWrapper(this)), jr_str(jls_cd7d13ceea728b08)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCKeyFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PCKeyFactory__initFields(this)
    Return 0
End Function
Function PCKeyFactory__new_0%()
    Local this%
    PCKeyFactory__clinit()
    this = jnew(jcid_PCKeyFactory, jsize_PCKeyFactory)
    PCKeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCKeyFactory__s_getInstance_0%()
    PCKeyFactory__clinit()
    Return PCKeyFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isSubmission_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (l_input = PCKeyFactory__uget_ENTER(this)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isDelete_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (l_input = PCKeyFactory__uget_DEL(this)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isBackSpace_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (l_input = PCKeyFactory__uget_BACK_SPACE(this)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isUp_1__pO%(this%, p_input%)
    Local l_input%, jt_0%
    l_input = p_input
    jt_0 = (l_input = PCKeyFactory__uget_DPAD_UP(this))
    If Not jt_0 Then
        jt_0 = (l_input = PCKeyFactory__uget_DPAD_UP2(this))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isDown_1__pO%(this%, p_input%)
    Local l_input%, jt_0%
    l_input = p_input
    jt_0 = (l_input = PCKeyFactory__uget_DPAD_DOWN(this))
    If Not jt_0 Then
        jt_0 = (l_input = PCKeyFactory__uget_DPAD_DOWN2(this))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isLeft_1__pO%(this%, p_input%)
    Local l_input%, jt_0%
    l_input = p_input
    jt_0 = (l_input = PCKeyFactory__uget_DPAD_LEFT(this))
    If Not jt_0 Then
        jt_0 = (l_input = PCKeyFactory__uget_DPAD_LEFT2(this))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isRight_1__pO%(this%, p_input%)
    Local l_input%, jt_0%
    l_input = p_input
    jt_0 = (l_input = PCKeyFactory__uget_DPAD_RIGHT(this))
    If Not jt_0 Then
        jt_0 = (l_input = PCKeyFactory__uget_DPAD_RIGHT2(this))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PCKeyFactory__m_isEnter_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (l_input = PCKeyFactory__uget_ENTER(this)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_02129bb861061d1a "X"
; jstr jls_03c7c0ace395d801 "s"
; jstr jls_0cc175b9c0f1b6a8 "a"
; jstr jls_0d61f8370cad1d41 "C"
; jstr jls_21c2e59531c87101 "Z"
; jstr jls_2510c39011c5be70 "h"
; jstr jls_2bbe23c0e8b3f638 "DEL"
; jstr jls_2db95e8e1a9267b7 "l"
; jstr jls_363b122c528f54df "j"
; jstr jls_3a3ea00cfc35332c "E"
; jstr jls_44c29edb103a2872 "P"
; jstr jls_4a8a08f09d37b737 "c"
; jstr jls_4b43b0aee35624cd "r"
; jstr jls_4c614360da93c0a0 "U"
; jstr jls_4d9b3e9fc12849d0 "COMMA"
; jstr jls_5206560a306a2e08 "V"
; jstr jls_57cec4137b614c87 "Y"
; jstr jls_5dbc98dcc983a707 "S"
; jstr jls_61e9c06ea9a85a50 "W"
; jstr jls_6506ae39fdca9845 "SPACE"
; jstr jls_69691c7bdcc3ce6d "M"
; jstr jls_696b031073e74bf2 "UNKNOWN"
; jstr jls_6f8f57715090da26 "m"
; jstr jls_7694f4a66316e53c "q"
; jstr jls_7b774effe4a349c6 "u"
; jstr jls_7b8b965ad4bca0e4 "n"
; jstr jls_7fc56270e7a70fa8 "A"
; jstr jls_800618943025315f "F"
; jstr jls_8277e0910d750195 "d"
; jstr jls_83878c9117133890 "p"
; jstr jls_865c0c0b4ab0e063 "i"
; jstr jls_8ce4b16b22b58894 "k"
; jstr jls_8d9c307cb7f3c4a3 "N"
; jstr jls_8fa14cdd754f91cc "f"
; jstr jls_91f4253ca587ca8a "Esc"
; jstr jls_92eb5ffee6ae2fec "b"
; jstr jls_9d5ed678fe57bcca "B"
; jstr jls_9e3669d19b675bd5 "v"
; jstr jls_a5f3c6a11b03839d "K"
; jstr jls_b2f5ff47436671b6 "g"
; jstr jls_b9ece18c950afbfa "T"
; jstr jls_c1d9f50f86825a1a "H"
; jstr jls_cd7d13ceea728b08 "Backspace"
; jstr jls_d1457b72c3fb323a "?"
; jstr jls_d20caec3b48a1eef "L"
; jstr jls_d95679752134a2d9 "o"
; jstr jls_dd7536794b63bf90 "I"
; jstr jls_dfcf28d0734569a6 "G"
; jstr jls_e1671797c52e15f7 "e"
; jstr jls_e1e1d3d40573127e "R"
; jstr jls_e358efa489f58062 "t"
; jstr jls_f09564c9ca56850d "Q"
; jstr jls_f1290186a5d0b1ce "w"
; jstr jls_f1851d5600eae616 "Enter"
; jstr jls_f186217753c37b9b "O"
; jstr jls_f623e75af30e62bb "D"
; jstr jls_fbade9e36a3f36d3 "z"
; jstr jls_ff44570aca824191 "J"

