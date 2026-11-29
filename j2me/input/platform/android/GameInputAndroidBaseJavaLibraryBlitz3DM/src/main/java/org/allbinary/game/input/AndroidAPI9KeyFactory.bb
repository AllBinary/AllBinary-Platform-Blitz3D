; jpackage org.allbinary.game.input
; jclass AndroidAPI9KeyFactory extends AndroidKeyFactory
Global AndroidAPI9KeyFactory__sinit% = 0
Global AndroidAPI9KeyFactory__sv_instance% = 0
Function AndroidAPI9KeyFactory__sget_instance%()
    AndroidAPI9KeyFactory__clinit()
    Return AndroidAPI9KeyFactory__sv_instance
    Return 0
End Function
Function AndroidAPI9KeyFactory__sset_instance%(v%)
    AndroidAPI9KeyFactory__clinit()
    AndroidAPI9KeyFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidAPI9KeyFactory__clinit%()
    If (AndroidAPI9KeyFactory__sinit <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__sinit = 1
    AndroidKeyFactory__clinit()
    AndroidAPI9KeyFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AndroidAPI9KeyFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidAPI9KeyFactory__s_getInstance_0%()
    AndroidAPI9KeyFactory__clinit()
    If (AndroidAPI9KeyFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AndroidAPI9KeyFactory__sset_instance(AndroidAPI9KeyFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AndroidAPI9KeyFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AndroidAPI9KeyFactory__init_0%(this%)
    AndroidKeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__initFields(this)
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_L1(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_L1(), jr_str(jls_6b7168dd498f8fb7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_R1(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_R1(), jr_str(jls_b8e80c3e97799c6a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_THUMBR(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_THUMBR(), jr_str(jls_d9090d6b4d98e7ab)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_THUMBL(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_THUMBL(), jr_str(jls_d98f67305f926571)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_START(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_START(), jr_str(jls_e221bf40cdbecc7d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_MODE(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_MODE(), jr_str(jls_7160ef4e3fe41866)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_B(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_B(), jr_str(jls_5b1696e99f92697d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_A(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_A(), jr_str(jls_6bdc1ae1babcd3c3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_X(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_X(), jr_str(jls_5881e73092c33efb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_Y(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_Y(), jr_str(jls_0d0b680475df1447)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_L2(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_L2(), jr_str(jls_b039f63acb059d17)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_R2(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_R2(), jr_str(jls_0260415c6e4aa5e0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_SELECT(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_SELECT(), jr_str(jls_71c0810c220faccb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_C(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_C(), jr_str(jls_e4049146c46bb2c8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI9KeyFactory__uset_KEYCODE_BUTTON_Z(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_Z(), jr_str(jls_7795bb952dbcf8c4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidAPI9KeyFactory__new_0%()
    Local this%
    AndroidAPI9KeyFactory__clinit()
    this = jnew(jcid_AndroidAPI9KeyFactory, jsize_AndroidAPI9KeyFactory)
    AndroidAPI9KeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0260415c6e4aa5e0 "BUTTON R2"
; jstr jls_0d0b680475df1447 "BUTTON Y"
; jstr jls_5881e73092c33efb "BUTTON X"
; jstr jls_5b1696e99f92697d "BUTTON B"
; jstr jls_6b7168dd498f8fb7 "BUTTON L1"
; jstr jls_6bdc1ae1babcd3c3 "BUTTON A"
; jstr jls_7160ef4e3fe41866 "BUTTON MODE"
; jstr jls_71c0810c220faccb "BUTTON SELECT"
; jstr jls_7795bb952dbcf8c4 "BUTTON Z"
; jstr jls_b039f63acb059d17 "BUTTON L2"
; jstr jls_b8e80c3e97799c6a "BUTTON R1"
; jstr jls_d9090d6b4d98e7ab "BUTTON THUMBR"
; jstr jls_d98f67305f926571 "BUTTON THUMBL"
; jstr jls_e221bf40cdbecc7d "BUTTON START"
; jstr jls_e4049146c46bb2c8 "BUTTON C"

