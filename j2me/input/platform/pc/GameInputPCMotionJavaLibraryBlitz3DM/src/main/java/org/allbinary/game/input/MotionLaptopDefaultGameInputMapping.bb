; jpackage org.allbinary.game.input
; jclass MotionLaptopDefaultGameInputMapping extends PersistentInputMapping
Global MotionLaptopDefaultGameInputMapping__sinit% = 0
Function MotionLaptopDefaultGameInputMapping__clinit%()
    If (MotionLaptopDefaultGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    MotionLaptopDefaultGameInputMapping__sinit = 1
    PersistentInputMapping__clinit()
    Return 0
    Return 0
End Function
Function MotionLaptopDefaultGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionLaptopDefaultGameInputMapping__init_0%(this%)
    Local l_pcKeyFactory%, l_inputToGameKeyMapping%, l_gameKeyFactory%, l_touchMotionGestureFactory%
    Local l_basicTouchInputFactory%
    PersistentInputMapping__init_1(this, jgetf_DEFAULT_INPUT_MAPPING_RECORD_ID(GamePersistanceStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionLaptopDefaultGameInputMapping__initFields(this)
    l_pcKeyFactory = PCKeyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputToGameKeyMapping = jm_getInputMapping_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyFactory = GameKeyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchMotionGestureFactory = TouchMotionGestureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicTouchInputFactory = BasicTouchInputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_FIRE(l_gameKeyFactory), jgetf_ENTER(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_FOUR(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf__P(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_p(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_DPAD_UP(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_DPAD_DOWN(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_DPAD_LEFT(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_DPAD_RIGHT(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf__Y(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf__I(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf__U(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf__H(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf__J(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf__N(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM5(l_gameKeyFactory), jgetf__M(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf_y(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf_i(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_u(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_h(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_j(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_n(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM5(l_gameKeyFactory), jgetf_m(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf__Q(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf__E(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf__W(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf__A(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf__D(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf__S(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM5(l_gameKeyFactory), jgetf__X(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf_q(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf_e(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_w(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_a(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_d(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_s(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM5(l_gameKeyFactory), jgetf_x(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_UP(l_touchMotionGestureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_DOWN(l_touchMotionGestureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_LEFT(l_touchMotionGestureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_RIGHT(l_touchMotionGestureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_UP(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_LEFT(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_RIGHT(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_DOWN(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM0(l_gameKeyFactory), jgetf_SPECIAL_BUTTON_FIVE(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf_SPECIAL_BUTTON_FOUR(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf_SPECIAL_BUTTON_THREE(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_SPECIAL_BUTTON_TWO(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM3(l_gameKeyFactory), jgetf_SPECIAL_BUTTON_ONE(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM2(l_gameKeyFactory), jgetf_SPECIAL_BUTTON_SIX(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM3(l_gameKeyFactory), jgetf_THREE(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM0(l_gameKeyFactory), jgetf_ZERO(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM0(l_gameKeyFactory), jgetf_ONE(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM0(l_gameKeyFactory), jgetf_SPACE(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_POUND(l_gameKeyFactory), jgetf_DEL(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_POUND(l_gameKeyFactory), jgetf_TWO(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_STAR(l_gameKeyFactory), jgetf_ESCAPE(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_STAR(l_gameKeyFactory), jgetf_STAR(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEVEL_DOWN(l_gameKeyFactory), jgetf_COMMA(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEVEL_UP(l_gameKeyFactory), jgetf_PERIOD(l_pcKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionLaptopDefaultGameInputMapping__new_0%()
    Local this%
    MotionLaptopDefaultGameInputMapping__clinit()
    this = jnew(jcid_MotionLaptopDefaultGameInputMapping, jsize_MotionLaptopDefaultGameInputMapping)
    MotionLaptopDefaultGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

