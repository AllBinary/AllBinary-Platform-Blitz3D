; jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
; jclass PaymentTransactionKeysFactory extends Object
; jfield PaymentTransactionKeysFactory TRXTYPE TENDER ACCT EXPDATE AMT AUTHCODE MICR CHECKNUM NAME STREET CITY STATE ZIP DL EMAIL COMMENT1 COMMENT2 ORIGID PONUM DESC DESC1TO4 INVNUM SHIPTOZIP SWIPE TAXAMT COMMCARD DUTYAMT FRIEGHTAMT ORDERDATE TAXEXEMPT COUNTRYCODE CUSTCODE CVV2 ABA ACCTTYPE DISCOUNT FIRSTNAME LASTNAME SHIPFROMZIP PRENOTE CHKTYPE DOB PHONENUM SS COMPANYNAME COUNTRY FREIGHTAMT SHIPTOCITY SHIPTOFIRSTNAME SHIPTOLASTNAME SHIPTOSTATE SHIPTOSTREET SPECIAL1 SPECIAL2 SPECIAL3 PARTNER VENDOR USER PWD CHKNUM AVSADDR AVSZIP PNREF RESPMSG RESULT ORIGRESULT STATUS FRAUDCODE FRAUDMSG ERRCODE SCORE REASON1 REASON2 REASON3 EXCEPTION1 EXCEPTION2 EXCEPTION3 EXCEPTION4 EXCEPTION5 EXCEPTION6 EXCEPTION7
Global PaymentTransactionKeysFactory__sinit% = 0
Global PaymentTransactionKeysFactory__sv_instance% = 0
Function PaymentTransactionKeysFactory__sget_instance%()
    PaymentTransactionKeysFactory__clinit()
    Return PaymentTransactionKeysFactory__sv_instance
    Return 0
End Function
Function PaymentTransactionKeysFactory__sset_instance%(v%)
    PaymentTransactionKeysFactory__clinit()
    PaymentTransactionKeysFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PaymentTransactionKeysFactory__clinit%()
    If (PaymentTransactionKeysFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__sinit = 1
    Object__clinit()
    PaymentTransactionKeysFactory__sv_instance = PaymentTransactionKeysFactory__new_0()
    Return 0
    Return 0
End Function
Function PaymentTransactionKeysFactory__initFields%(this%)
    PaymentTransactionKeysFactory__uset_TRXTYPE(this, PaymentTransactionKeys__new_1(jr_str(jls_928ec90508116e5d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_TENDER(this, PaymentTransactionKeys__new_1(jr_str(jls_7e8a0c29dae10480)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ACCT(this, PaymentTransactionKeys__new_1(jr_str(jls_a2c88391b3867f41)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXPDATE(this, PaymentTransactionKeys__new_1(jr_str(jls_a752af6a3bdc9bf8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_AMT(this, PaymentTransactionKeys__new_1(jr_str(jls_93037c7a3d3b1a0c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_AUTHCODE(this, PaymentTransactionKeys__new_1(jr_str(jls_5fb76679fc36f9f4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_MICR(this, PaymentTransactionKeys__new_1(jr_str(jls_47f4cab408aa645e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_CHECKNUM(this, PaymentTransactionKeys__new_1(jr_str(jls_b51140eb29997961)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_NAME(this, PaymentTransactionKeys__new_1(jr_str(jls_ad32e604e17467fc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_STREET(this, PaymentTransactionKeys__new_1(jr_str(jls_78fce82336bbbdca)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_CITY(this, PaymentTransactionKeys__new_1(jr_str(jls_8592146284319951)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_STATE(this, PaymentTransactionKeys__new_1(jr_str(jls_2b848a8cc886d253)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ZIP(this, PaymentTransactionKeys__new_1(jr_str(jls_4348f938bbddd847)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_DL(this, PaymentTransactionKeys__new_1(jr_str(jls_f5ce9f5cb682a1f8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EMAIL(this, PaymentTransactionKeys__new_1(jr_str(jls_61a649a33f2869e5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_COMMENT1(this, PaymentTransactionKeys__new_1(jr_str(jls_33553049cbca9358)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_COMMENT2(this, PaymentTransactionKeys__new_1(jr_str(jls_d33244afb36cfd35)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ORIGID(this, PaymentTransactionKeys__new_1(jr_str(jls_e5114d3be5447f9c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_PONUM(this, PaymentTransactionKeys__new_1(jr_str(jls_01dca1e9d5e11767)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_DESC(this, PaymentTransactionKeys__new_1(jr_str(jls_93e7f5367aaabc17)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_DESC1TO4(this, PaymentTransactionKeys__new_1(jr_str(jls_fc0568a60d066692)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_INVNUM(this, PaymentTransactionKeys__new_1(jr_str(jls_5a20948a6a3a4f39)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPTOZIP(this, PaymentTransactionKeys__new_1(jr_str(jls_ea87debc413d847b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SWIPE(this, PaymentTransactionKeys__new_1(jr_str(jls_4312751253972df7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_TAXAMT(this, PaymentTransactionKeys__new_1(jr_str(jls_d1d452aec73546bf)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_COMMCARD(this, PaymentTransactionKeys__new_1(jr_str(jls_32e3491737b83474)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_DUTYAMT(this, PaymentTransactionKeys__new_1(jr_str(jls_cea67379c146e97f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_FRIEGHTAMT(this, PaymentTransactionKeys__new_1(jr_str(jls_f9294aee4f812c77)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ORDERDATE(this, PaymentTransactionKeys__new_1(jr_str(jls_5f1bebd4be1f6832)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_TAXEXEMPT(this, PaymentTransactionKeys__new_1(jr_str(jls_6cc3a3ffbe892e04)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_COUNTRYCODE(this, PaymentTransactionKeys__new_1(jr_str(jls_ef23889338b84285)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_CUSTCODE(this, PaymentTransactionKeys__new_1(jr_str(jls_bbddcd21b2ac171f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_CVV2(this, PaymentTransactionKeys__new_1(jr_str(jls_710d78d8c02a4df1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ABA(this, PaymentTransactionKeys__new_1(jr_str(jls_38741ea2d795b2dc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ACCTTYPE(this, PaymentTransactionKeys__new_1(jr_str(jls_57e22a9b22e92f54)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_DISCOUNT(this, PaymentTransactionKeys__new_1(jr_str(jls_a37c54c25c2daae9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_FIRSTNAME(this, PaymentTransactionKeys__new_1(jr_str(jls_ea4e637681560e84)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_LASTNAME(this, PaymentTransactionKeys__new_1(jr_str(jls_0e2b67efc339c633)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPFROMZIP(this, PaymentTransactionKeys__new_1(jr_str(jls_9cec2bad1ba80238)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_PRENOTE(this, PaymentTransactionKeys__new_1(jr_str(jls_3eda380828db9c8b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_CHKTYPE(this, PaymentTransactionKeys__new_1(jr_str(jls_246baa7b679a52b2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_DOB(this, PaymentTransactionKeys__new_1(jr_str(jls_202d9366bb8201f0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_PHONENUM(this, PaymentTransactionKeys__new_1(jr_str(jls_f86d8d49b6b6f3ed)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SS(this, PaymentTransactionKeys__new_1(jr_str(jls_d53aeb78abc83a52)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_COMPANYNAME(this, PaymentTransactionKeys__new_1(jr_str(jls_9fbe0bd2a6fca91b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_COUNTRY(this, PaymentTransactionKeys__new_1(jr_str(jls_6ddc09dc456001d9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_FREIGHTAMT(this, PaymentTransactionKeys__new_1(jr_str(jls_4e1b22a7454d144a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPTOCITY(this, PaymentTransactionKeys__new_1(jr_str(jls_153dd188dfb923d5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPTOFIRSTNAME(this, PaymentTransactionKeys__new_1(jr_str(jls_105d4ff96719444b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPTOLASTNAME(this, PaymentTransactionKeys__new_1(jr_str(jls_a871a43499ff3e66)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPTOSTATE(this, PaymentTransactionKeys__new_1(jr_str(jls_af44c5fb3fd211b5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SHIPTOSTREET(this, PaymentTransactionKeys__new_1(jr_str(jls_f07f46aeb54f2874)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SPECIAL1(this, PaymentTransactionKeys__new_1(jr_str(jls_7bf6550994c7edde)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SPECIAL2(this, PaymentTransactionKeys__new_1(jr_str(jls_80d247658292a825)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SPECIAL3(this, PaymentTransactionKeys__new_1(jr_str(jls_41dd67c56e22e4b6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_PARTNER(this, PaymentTransactionKeys__new_1(jr_str(jls_9ed8acdfad2eaad7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_VENDOR(this, PaymentTransactionKeys__new_1(jr_str(jls_58b3a4895f94d6dc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_USER(this, PaymentTransactionKeys__new_1(jr_str(jls_2e40ad879e955201)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_PWD(this, PaymentTransactionKeys__new_1(jr_str(jls_0d35c1f17675a8a2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_CHKNUM(this, PaymentTransactionKeys__new_1(jr_str(jls_ea2ff3f18e4888f7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_AVSADDR(this, PaymentTransactionKeys__new_1(jr_str(jls_80bc342bec96a901)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_AVSZIP(this, PaymentTransactionKeys__new_1(jr_str(jls_afb65e3f22599278)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_PNREF(this, PaymentTransactionKeys__new_1(jr_str(jls_ddfe109163ae7972)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_RESPMSG(this, PaymentTransactionKeys__new_1(jr_str(jls_7eaa12645ad31471)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_RESULT(this, PaymentTransactionKeys__new_1(jr_str(jls_928d65c3e1f4f973)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ORIGRESULT(this, PaymentTransactionKeys__new_1(jr_str(jls_f37086fd96bec8bc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_STATUS(this, PaymentTransactionKeys__new_1(jr_str(jls_5f241c8c8f985b3c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_FRAUDCODE(this, PaymentTransactionKeys__new_1(jr_str(jls_c4e61cadf697e87e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_FRAUDMSG(this, PaymentTransactionKeys__new_1(jr_str(jls_6e11d65f9eb9bb53)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_ERRCODE(this, PaymentTransactionKeys__new_1(jr_str(jls_2890135fca4272ed)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_SCORE(this, PaymentTransactionKeys__new_1(jr_str(jls_c9b2281fa6fd4038)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_REASON1(this, PaymentTransactionKeys__new_1(jr_str(jls_555c661dfccae075)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_REASON2(this, PaymentTransactionKeys__new_1(jr_str(jls_aa7f0b4111e8581c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_REASON3(this, PaymentTransactionKeys__new_1(jr_str(jls_1755ac230db76d4b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION1(this, PaymentTransactionKeys__new_1(jr_str(jls_ca3bff48a5313b0c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION2(this, PaymentTransactionKeys__new_1(jr_str(jls_5262832b35577505)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION3(this, PaymentTransactionKeys__new_1(jr_str(jls_b82f2f59f962a2dc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION4(this, PaymentTransactionKeys__new_1(jr_str(jls_5ba37712b077caff)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION5(this, PaymentTransactionKeys__new_1(jr_str(jls_d76b68854a617738)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION6(this, PaymentTransactionKeys__new_1(jr_str(jls_f75d041b05aa34e4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeysFactory__uset_EXCEPTION7(this, PaymentTransactionKeys__new_1(jr_str(jls_0cd33e45b38acf3b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTransactionKeysFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PaymentTransactionKeysFactory__initFields(this)
    Return 0
End Function
Function PaymentTransactionKeysFactory__new_0%()
    Local this%
    PaymentTransactionKeysFactory__clinit()
    this = jnew(jcid_PaymentTransactionKeysFactory, jsize_PaymentTransactionKeysFactory)
    PaymentTransactionKeysFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTransactionKeysFactory__s_getInstance_0%()
    PaymentTransactionKeysFactory__clinit()
    Return PaymentTransactionKeysFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_01dca1e9d5e11767 "PONUM"
; jstr jls_0cd33e45b38acf3b "EXCEPTION7"
; jstr jls_0d35c1f17675a8a2 "PWD"
; jstr jls_0e2b67efc339c633 "LASNAME"
; jstr jls_105d4ff96719444b "SHIPTOFIRSTNAME"
; jstr jls_153dd188dfb923d5 "SHIPTOCITY"
; jstr jls_1755ac230db76d4b "REASON3"
; jstr jls_202d9366bb8201f0 "DOB"
; jstr jls_246baa7b679a52b2 "CHKTYPE"
; jstr jls_2890135fca4272ed "ERRCODE"
; jstr jls_2b848a8cc886d253 "STATE"
; jstr jls_2e40ad879e955201 "USER"
; jstr jls_32e3491737b83474 "COMMCARD"
; jstr jls_33553049cbca9358 "COMMENT1"
; jstr jls_38741ea2d795b2dc "ABA"
; jstr jls_3eda380828db9c8b "PRENOTE"
; jstr jls_41dd67c56e22e4b6 "SPECIAL3"
; jstr jls_4312751253972df7 "SWIPE"
; jstr jls_4348f938bbddd847 "ZIP"
; jstr jls_47f4cab408aa645e "MICR"
; jstr jls_4e1b22a7454d144a "FREIGHTAMT"
; jstr jls_5262832b35577505 "EXCEPTION2"
; jstr jls_555c661dfccae075 "REASON1"
; jstr jls_57e22a9b22e92f54 "ACCTTYPE"
; jstr jls_58b3a4895f94d6dc "VENDOR"
; jstr jls_5a20948a6a3a4f39 "INVNUM"
; jstr jls_5ba37712b077caff "EXCEPTION4"
; jstr jls_5f1bebd4be1f6832 "ORDERDATE"
; jstr jls_5f241c8c8f985b3c "STATUS"
; jstr jls_5fb76679fc36f9f4 "AUTHCODE"
; jstr jls_61a649a33f2869e5 "EMAIL"
; jstr jls_6cc3a3ffbe892e04 "TAXEXEMPT"
; jstr jls_6ddc09dc456001d9 "COUNTRY"
; jstr jls_6e11d65f9eb9bb53 "FRAUDMSG"
; jstr jls_710d78d8c02a4df1 "CVV2"
; jstr jls_78fce82336bbbdca "STREET"
; jstr jls_7bf6550994c7edde "SPECIAL1"
; jstr jls_7e8a0c29dae10480 "TENDER"
; jstr jls_7eaa12645ad31471 "RESPMSG"
; jstr jls_80bc342bec96a901 "AVSADDR"
; jstr jls_80d247658292a825 "SPECIAL2"
; jstr jls_8592146284319951 "CITY"
; jstr jls_928d65c3e1f4f973 "RESULT"
; jstr jls_928ec90508116e5d "TRXTYPE"
; jstr jls_93037c7a3d3b1a0c "AMT"
; jstr jls_93e7f5367aaabc17 "PaymentTransactionDESC"
; jstr jls_9cec2bad1ba80238 "SHIPFROMZIP"
; jstr jls_9ed8acdfad2eaad7 "PARTNER"
; jstr jls_9fbe0bd2a6fca91b "COMPANYNAME"
; jstr jls_a2c88391b3867f41 "ACCT"
; jstr jls_a37c54c25c2daae9 "DISCOUNT"
; jstr jls_a752af6a3bdc9bf8 "EXPDATE"
; jstr jls_a871a43499ff3e66 "SHIPTOLASTNAME"
; jstr jls_aa7f0b4111e8581c "REASON2"
; jstr jls_ad32e604e17467fc "NAME"
; jstr jls_af44c5fb3fd211b5 "SHIPTOSTATE"
; jstr jls_afb65e3f22599278 "AVSZIP"
; jstr jls_b51140eb29997961 "CHECKNUM"
; jstr jls_b82f2f59f962a2dc "EXCEPTION3"
; jstr jls_bbddcd21b2ac171f "CUSTCODE"
; jstr jls_c4e61cadf697e87e "FRAUDCODE"
; jstr jls_c9b2281fa6fd4038 "SCORE"
; jstr jls_ca3bff48a5313b0c "EXCEPTION1"
; jstr jls_cea67379c146e97f "DUTYAMT"
; jstr jls_d1d452aec73546bf "TAXAMT"
; jstr jls_d33244afb36cfd35 "COMMENT2"
; jstr jls_d53aeb78abc83a52 "SS"
; jstr jls_d76b68854a617738 "EXCEPTION5"
; jstr jls_ddfe109163ae7972 "PNREF"
; jstr jls_e5114d3be5447f9c "ORIGID"
; jstr jls_ea2ff3f18e4888f7 "CHKNUM"
; jstr jls_ea4e637681560e84 "FIRSTNAME"
; jstr jls_ea87debc413d847b "SHIPTOZIP"
; jstr jls_ef23889338b84285 "COUNTRYCODE"
; jstr jls_f07f46aeb54f2874 "SHIPTOSTREET"
; jstr jls_f37086fd96bec8bc "ORIGRESULT"
; jstr jls_f5ce9f5cb682a1f8 "DL"
; jstr jls_f75d041b05aa34e4 "EXCEPTION6"
; jstr jls_f86d8d49b6b6f3ed "PHONENUM"
; jstr jls_f9294aee4f812c77 "FRIEGHTAMT"
; jstr jls_fc0568a60d066692 "DESC1TO4"

