package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報スナップ情報取得結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2007/01/16 服部 俊平 v2_2-28 変更
 */
public final class AlarmSnapInfoGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmSnapInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 比較元･警報発生日時です。
     */
    private String motKhatuDt;

    /**
     * 比較元･警報内容CDです。
     */
    private int motKeihouCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･警報内容名称です。
     */
    private String motKeihouNm;

    /**
     * 比較元･警報種別CDです。
     */
    private int motKeihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･警報種別名称です。
     */
    private String motKeihousbtNm;

    /**
     * 比較元･警報日時識別です。
     */
    private int motKeihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 比較元･警報識別CDです。
     */
    private int motKeihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･対応分類CDです。
     */
    private int motTaioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･対応分類名称です。
     */
    private String motTaioubunruiNm;

    /**
     * 比較元･共有フラグ名称です。
     */
    private String motKyoyuFlgNm;

    /**
     * 比較元･計測端子種別CDです。
     */
    private int motKeisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･検出値/設定値1名称です。
     */
    private String motSetteisbt1Nm;

    /**
     * 比較元･設定値/設定値2名称です。
     */
    private String motSetteisbt2Nm;

    /**
     * 比較元･検出値/設定値1です。
     */
    private BigDecimal motSettei1;

    /**
     * 比較元･設定値/設定値2です。
     */
    private BigDecimal motSettei2;

    /**
     * 比較元･計測単位CDです。
     */
    private int motKeisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･計測単位名称です。
     */
    private String motKeisokutaniNm;

    /**
     * 比較元･極性です。
     */
    private String motKyokusei;

    /**
     * 比較元･計測値エラーコードです。
     */
    private int motKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･計測値エラー名称です。
     */
    private String motKeisokuErrNm;

    //v2_2-28 追加開始
    /**
     * 比較元･設定値状態識別CDです。
     */
    private int motSetteiJyotaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･設定値状態識別名称です。
     */
    private String motSetteiJyotaiSbtNm = null;
    //v2_2-28 追加終了

    /**
     * 比較先･警報発生日時です。
     */
    private String sakKhatuDt;

    /**
     * 比較先･警報内容CDです。
     */
    private int sakKeihouCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･警報内容名称です。
     */
    private String sakKeihouNm;

    /**
     * 比較先･警報種別CDです。
     */
    private int sakKeihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･警報種別名称です。
     */
    private String sakKeihousbtNm;

    /**
     * 比較先･警報日時識別です。
     */
    private int sakKeihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 比較先･警報識別CDです。
     */
    private int sakKeihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･対応分類CDです。
     */
    private int sakTaioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･対応分類名称です。
     */
    private String sakTaioubunruiNm;

    /**
     * 比較先･共有フラグ名称です。
     */
    private String sakKyoyuFlgNm;

    /**
     * 比較先･計測端子種別CDです。
     */
    private int sakKeisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･検出値/設定値1名称です。
     */
    private String sakSetteisbt1Nm;

    /**
     * 比較先･設定値/設定値2名称です。
     */
    private String sakSetteisbt2Nm;

    /**
     * 比較先･検出値/設定値1です。
     */
    private BigDecimal sakSettei1;

    /**
     * 比較先･設定値/設定値2です。
     */
    private BigDecimal sakSettei2;

    /**
     * 比較先･計測単位CDです。
     */
    private int sakKeisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･計測単位名称です。
     */
    private String sakKeisokutaniNm;

    /**
     * 比較先･極性です。
     */
    private String sakKyokusei;

    /**
     * 比較先･計測値エラーコードです。
     */
    private int sakKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･計測値エラー名称です。
     */
    private String sakKeisokuErrNm;

    //v2_2-28 追加開始
    /**
     * 比較先･設定値状態識別CDです。
     */
    private int sakSetteiJyotaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･設定値状態識別名称です。
     */
    private String sakSetteiJyotaiSbtNm = null;
    //v2_2-28 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmSnapInfoGetRsltBO() {

    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 比較元･警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報発生日時
     */
    public String getMotKhatuDt() {
        return motKhatuDt;
    }

    /**
     * <p>[概 要] 比較元･警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKhatuDt 比較元･警報発生日時
     */
    public void setMotKhatuDt(String newMotKhatuDt) {
        motKhatuDt = newMotKhatuDt;
    }

    /**
     * <p>[概 要] 比較元･警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報内容CD
     */
    public int getMotKeihouCd() {
        return motKeihouCd;
    }

    /**
     * <p>[概 要] 比較元･警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeihouCd 比較元･警報内容CD
     */
    public void setMotKeihouCd(int newMotKeihouCd) {
        motKeihouCd = newMotKeihouCd;
    }

    /**
     * <p>[概 要] 比較元･警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報内容名称
     */
    public String getMotKeihouNm() {
        return motKeihouNm;
    }

    /**
     * <p>[概 要] 比較元･警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeihouNm 比較元･警報内容名称
     */
    public void setMotKeihouNm(String newMotKeihouNm) {
        motKeihouNm = newMotKeihouNm;
    }

    /**
     * <p>[概 要] 比較元･警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報種別CD
     */
    public int getMotKeihousbtCd() {
        return motKeihousbtCd;
    }

    /**
     * <p>[概 要] 比較元･警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeihousbtCd 比較元･警報種別CD
     */
    public void setMotKeihousbtCd(int newMotKeihousbtCd) {
        motKeihousbtCd = newMotKeihousbtCd;
    }

    /**
     * <p>[概 要] 比較元･警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報種別名称
     */
    public String getMotKeihousbtNm() {
        return motKeihousbtNm;
    }

    /**
     * <p>[概 要] 比較元･警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeihousbtNm 比較元･警報種別名称
     */
    public void setMotKeihousbtNm(String newMotKeihousbtNm) {
        motKeihousbtNm = newMotKeihousbtNm;
    }

    /**
     * <p>[概 要] 比較元･警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報日時識別
     */
    public int getMotKeihodtSbt() {
        return motKeihodtSbt;
    }

    /**
     * <p>[概 要] 比較元･警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeihodtSbt 比較元･警報日時識別
     */
    public void setMotKeihodtSbt(int newMotKeihodtSbt) {
        motKeihodtSbt = newMotKeihodtSbt;
    }

    /**
     * <p>[概 要] 比較元･警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･警報識別CD
     */
    public int getMotKeihoSibtCd() {
        return motKeihoSibtCd;
    }

    /**
     * <p>[概 要] 比較元･警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeihoSibtCd 比較元･警報識別CD
     */
    public void setMotKeihoSibtCd(int newMotKeihoSibtCd) {
        motKeihoSibtCd = newMotKeihoSibtCd;
    }

    /**
     * <p>[概 要] 比較元･対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･対応分類CD
     */
    public int getMotTaioubunruiCd() {
        return motTaioubunruiCd;
    }

    /**
     * <p>[概 要] 比較元･対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotTaioubunruiCd 比較元･対応分類CD
     */
    public void setMotTaioubunruiCd(int newMotTaioubunruiCd) {
        motTaioubunruiCd = newMotTaioubunruiCd;
    }

    /**
     * <p>[概 要] 比較元･対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･対応分類名称
     */
    public String getMotTaioubunruiNm() {
        return motTaioubunruiNm;
    }

    /**
     * <p>[概 要] 比較元･対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotTaioubunruiNm 比較元･対応分類名称
     */
    public void setMotTaioubunruiNm(String newMotTaioubunruiNm) {
        motTaioubunruiNm = newMotTaioubunruiNm;
    }

    /**
     * <p>[概 要] 比較元･共有フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･共有フラグ名称
     */
    public String getMotKyoyuFlgNm() {
        return motKyoyuFlgNm;
    }

    /**
     * <p>[概 要] 比較元･共有フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKyoyuFlgNm 比較元･共有フラグ名称
     */
    public void setMotKyoyuFlgNm(String newMotKyoyuFlgNm) {
        motKyoyuFlgNm = newMotKyoyuFlgNm;
    }

    /**
     * <p>[概 要] 比較元･計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測端子種別CD
     */
    public int getMotKeisokutansisbtCd() {
        return motKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較元･計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokutansisbtCd 比較元･計測端子種別CD
     */
    public void setMotKeisokutansisbtCd(int newMotKeisokutansisbtCd) {
        motKeisokutansisbtCd = newMotKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較元･検出値/設定値1名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･検出値/設定値1名称
     */
    public String getMotSetteisbt1Nm() {
        return motSetteisbt1Nm;
    }

    /**
     * <p>[概 要] 比較元･検出値/設定値1名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotSetteisbt1Nm 比較元･検出値/設定値1名称
     */
    public void setMotSetteisbt1Nm(String newMotSetteisbt1Nm) {
        motSetteisbt1Nm = newMotSetteisbt1Nm;
    }

    /**
     * <p>[概 要] 比較元･設定値/設定値2名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･設定値/設定値2名称
     */
    public String getMotSetteisbt2Nm() {
        return motSetteisbt2Nm;
    }

    /**
     * <p>[概 要] 比較元･設定値/設定値2名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotSetteisbt2Nm 比較元･設定値/設定値2名称
     */
    public void setMotSetteisbt2Nm(String newMotSetteisbt2Nm) {
        motSetteisbt2Nm = newMotSetteisbt2Nm;
    }

    /**
     * <p>[概 要] 比較元･検出値/設定値1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･検出値/設定値1
     */
    public BigDecimal getMotSettei1() {
        return motSettei1;
    }

    /**
     * <p>[概 要] 比較元･検出値/設定値1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotSettei1 比較元･検出値/設定値1
     */
    public void setMotSettei1(BigDecimal newMotSettei1) {
        motSettei1 = newMotSettei1;
    }

    /**
     * <p>[概 要] 比較元･設定値/設定値2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･設定値/設定値2
     */
    public BigDecimal getMotSettei2() {
        return motSettei2;
    }

    /**
     * <p>[概 要] 比較元･設定値/設定値2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotSettei2 比較元･設定値/設定値2
     */
    public void setMotSettei2(BigDecimal newMotSettei2) {
        motSettei2 = newMotSettei2;
    }

    /**
     * <p>[概 要] 比較元･計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測単位CD
     */
    public int getMotKeisokutaniCd() {
        return motKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較元･計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokutaniCd 比較元･計測単位CD
     */
    public void setMotKeisokutaniCd(int newMotKeisokutaniCd) {
        motKeisokutaniCd = newMotKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較元･計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測単位名称
     */
    public String getMotKeisokutaniNm() {
        return motKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較元･計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokutaniNm 比較元･計測単位名称
     */
    public void setMotKeisokutaniNm(String newMotKeisokutaniNm) {
        motKeisokutaniNm = newMotKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較元･極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･極性
     */
    public String getMotKyokusei() {
        return motKyokusei;
    }

    /**
     * <p>[概 要] 比較元･極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKyokusei 比較元･極性
     */
    public void setMotKyokusei(String newMotKyokusei) {
        motKyokusei = newMotKyokusei;
    }

    /**
     * <p>[概 要] 比較元･計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測値エラーコード
     */
    public int getMotKeisokuErrCd() {
        return motKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較元･計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokuErrCd 比較元･計測値エラーコード
     */
    public void setMotKeisokuErrCd(int newMotKeisokuErrCd) {
        motKeisokuErrCd = newMotKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較元･計測値エラー名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測値エラー名称
     */
    public String getMotKeisokuErrNm() {
        return motKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較元･計測値エラー名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokuErrNm 比較元･計測値エラー名称
     */
    public void setMotKeisokuErrNm(String newMotKeisokuErrNm) {
        motKeisokuErrNm = newMotKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較元･設定値状態識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @return motSetteiJyotaiSbtCd 比較元･設定値状態識別CD
     */
    public int getMotSetteiJyotaiSbtCd() {
        return motSetteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 比較元･設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @param newMotSetteiJyotaiSbtCd 比較元･設定値状態識別CD
     */
    public void setMotSetteiJyotaiSbtCd(int newMotSetteiJyotaiSbtCd) {
        motSetteiJyotaiSbtCd = newMotSetteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 比較元･設定値状態識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @return motSetteiJyotaiSbtNm 比較元･設定値状態識別名称
     */
    public String getMotSetteiJyotaiSbtNm() {
        return motSetteiJyotaiSbtNm;
    }

    /**
     * <p>[概 要] 比較元･設定値状態識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @param newMotSetteiJyotaiSbtNm 比較元･設定値状態識別名称
     */
    public void setMotSetteiJyotaiSbtNm(String newMotSetteiJyotaiSbtNm) {
        motSetteiJyotaiSbtNm = newMotSetteiJyotaiSbtNm;
    }

    /**
     * <p>[概 要] 比較先･警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報発生日時
     */
    public String getSakKhatuDt() {
        return sakKhatuDt;
    }

    /**
     * <p>[概 要] 比較先･警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKhatuDt 比較先･警報発生日時
     */
    public void setSakKhatuDt(String newSakKhatuDt) {
        sakKhatuDt = newSakKhatuDt;
    }

    /**
     * <p>[概 要] 比較先･警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報内容CD
     */
    public int getSakKeihouCd() {
        return sakKeihouCd;
    }

    /**
     * <p>[概 要] 比較先･警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeihouCd 比較先･警報内容CD
     */
    public void setSakKeihouCd(int newSakKeihouCd) {
        sakKeihouCd = newSakKeihouCd;
    }

    /**
     * <p>[概 要] 比較先･警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報内容名称
     */
    public String getSakKeihouNm() {
        return sakKeihouNm;
    }

    /**
     * <p>[概 要] 比較先･警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeihouNm 比較先･警報内容名称
     */
    public void setSakKeihouNm(String newSakKeihouNm) {
        sakKeihouNm = newSakKeihouNm;
    }

    /**
     * <p>[概 要] 比較先･警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報種別CD
     */
    public int getSakKeihousbtCd() {
        return sakKeihousbtCd;
    }

    /**
     * <p>[概 要] 比較先･警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeihousbtCd 比較先･警報種別CD
     */
    public void setSakKeihousbtCd(int newSakKeihousbtCd) {
        sakKeihousbtCd = newSakKeihousbtCd;
    }

    /**
     * <p>[概 要] 比較先･警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報種別名称
     */
    public String getSakKeihousbtNm() {
        return sakKeihousbtNm;
    }

    /**
     * <p>[概 要] 比較先･警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeihousbtNm 比較先･警報種別名称
     */
    public void setSakKeihousbtNm(String newSakKeihousbtNm) {
        sakKeihousbtNm = newSakKeihousbtNm;
    }

    /**
     * <p>[概 要] 比較先･警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報日時識別
     */
    public int getSakKeihodtSbt() {
        return sakKeihodtSbt;
    }

    /**
     * <p>[概 要] 比較先･警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeihodtSbt 比較先･警報日時識別
     */
    public void setSakKeihodtSbt(int newSakKeihodtSbt) {
        sakKeihodtSbt = newSakKeihodtSbt;
    }

    /**
     * <p>[概 要] 比較先･警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･警報識別CD
     */
    public int getSakKeihoSibtCd() {
        return sakKeihoSibtCd;
    }

    /**
     * <p>[概 要] 比較先･警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeihoSibtCd 比較先･警報識別CD
     */
    public void setSakKeihoSibtCd(int newSakKeihoSibtCd) {
        sakKeihoSibtCd = newSakKeihoSibtCd;
    }

    /**
     * <p>[概 要] 比較先･対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･対応分類CD
     */
    public int getSakTaioubunruiCd() {
        return sakTaioubunruiCd;
    }

    /**
     * <p>[概 要] 比較先･対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakTaioubunruiCd 比較先･対応分類CD
     */
    public void setSakTaioubunruiCd(int newSakTaioubunruiCd) {
        sakTaioubunruiCd = newSakTaioubunruiCd;
    }

    /**
     * <p>[概 要] 比較先･対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･対応分類名称
     */
    public String getSakTaioubunruiNm() {
        return sakTaioubunruiNm;
    }

    /**
     * <p>[概 要] 比較先･対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakTaioubunruiNm 比較先･対応分類名称
     */
    public void setSakTaioubunruiNm(String newSakTaioubunruiNm) {
        sakTaioubunruiNm = newSakTaioubunruiNm;
    }

    /**
     * <p>[概 要] 比較先･共有フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･共有フラグ名称
     */
    public String getSakKyoyuFlgNm() {
        return sakKyoyuFlgNm;
    }

    /**
     * <p>[概 要] 比較先･共有フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKyoyuFlgNm 比較先･共有フラグ名称
     */
    public void setSakKyoyuFlgNm(String newSakKyoyuFlgNm) {
        sakKyoyuFlgNm = newSakKyoyuFlgNm;
    }

    /**
     * <p>[概 要] 比較先･計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測端子種別CD
     */
    public int getSakKeisokutansisbtCd() {
        return sakKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較先･計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokutansisbtCd 比較先･計測端子種別CD
     */
    public void setSakKeisokutansisbtCd(int newSakKeisokutansisbtCd) {
        sakKeisokutansisbtCd = newSakKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較先･検出値/設定値1名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･検出値/設定値1名称
     */
    public String getSakSetteisbt1Nm() {
        return sakSetteisbt1Nm;
    }

    /**
     * <p>[概 要] 比較先･検出値/設定値1名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakSetteisbt1Nm 比較先･検出値/設定値1名称
     */
    public void setSakSetteisbt1Nm(String newSakSetteisbt1Nm) {
        sakSetteisbt1Nm = newSakSetteisbt1Nm;
    }

    /**
     * <p>[概 要] 比較先･設定値/設定値2名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･設定値/設定値2名称
     */
    public String getSakSetteisbt2Nm() {
        return sakSetteisbt2Nm;
    }

    /**
     * <p>[概 要] 比較先･設定値/設定値2名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakSetteisbt2Nm 比較先･設定値/設定値2名称
     */
    public void setSakSetteisbt2Nm(String newSakSetteisbt2Nm) {
        sakSetteisbt2Nm = newSakSetteisbt2Nm;
    }

    /**
     * <p>[概 要] 比較先･検出値/設定値1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･検出値/設定値1
     */
    public BigDecimal getSakSettei1() {
        return sakSettei1;
    }

    /**
     * <p>[概 要] 比較先･検出値/設定値1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakSettei1 比較先･検出値/設定値1
     */
    public void setSakSettei1(BigDecimal newSakSettei1) {
        sakSettei1 = newSakSettei1;
    }

    /**
     * <p>[概 要] 比較先･設定値/設定値2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･設定値/設定値2
     */
    public BigDecimal getSakSettei2() {
        return sakSettei2;
    }

    /**
     * <p>[概 要] 比較先･設定値/設定値2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakSettei2 比較先･設定値/設定値2
     */
    public void setSakSettei2(BigDecimal newSakSettei2) {
        sakSettei2 = newSakSettei2;
    }

    /**
     * <p>[概 要] 比較先･計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測単位CD
     */
    public int getSakKeisokutaniCd() {
        return sakKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較先･計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokutaniCd 比較先･計測単位CD
     */
    public void setSakKeisokutaniCd(int newSakKeisokutaniCd) {
        sakKeisokutaniCd = newSakKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較先･計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測単位名称
     */
    public String getSakKeisokutaniNm() {
        return sakKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較先･計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokutaniNm 比較先･計測単位名称
     */
    public void setSakKeisokutaniNm(String newSakKeisokutaniNm) {
        sakKeisokutaniNm = newSakKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較先･極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･極性
     */
    public String getSakKyokusei() {
        return sakKyokusei;
    }

    /**
     * <p>[概 要] 比較先･極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKyokusei 比較先･極性
     */
    public void setSakKyokusei(String newSakKyokusei) {
        sakKyokusei = newSakKyokusei;
    }

    /**
     * <p>[概 要] 比較先･計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測値エラーコード
     */
    public int getSakKeisokuErrCd() {
        return sakKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較先･計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokuErrCd 比較先･計測値エラーコード
     */
    public void setSakKeisokuErrCd(int newSakKeisokuErrCd) {
        sakKeisokuErrCd = newSakKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較先･計測値エラー名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測値エラー名称
     */
    public String getSakKeisokuErrNm() {
        return sakKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較先･計測値エラー名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokuErrNm 比較先･計測値エラー名称
     */
    public void setSakKeisokuErrNm(String newSakKeisokuErrNm) {
        sakKeisokuErrNm = newSakKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較先･設定値状態識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @return sakSetteiJyotaiSbtCd 比較先･設定値状態識別CD
     */
    public int getSakSetteiJyotaiSbtCd() {
        return sakSetteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 比較先･設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @param newSakSetteiJyotaiSbtCd 比較先･設定値状態識別CD
     */
    public void setSakSetteiJyotaiSbtCd(int newSakSetteiJyotaiSbtCd) {
        sakSetteiJyotaiSbtCd = newSakSetteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 比較先･設定値状態識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @return sakSetteiJyotaiSbtNm 比較先･設定値状態識別名称
     */
    public String getSakSetteiJyotaiSbtNm() {
        return sakSetteiJyotaiSbtNm;
    }

    /**
     * <p>[概 要] 比較先･設定値状態識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-28 追加</p>
     * @param newSakSetteiJyotaiSbtNm 比較先･設定値状態識別名称
     */
    public void setSakSetteiJyotaiSbtNm(String newSakSetteiJyotaiSbtNm) {
        sakSetteiJyotaiSbtNm = newSakSetteiJyotaiSbtNm;
    }
    
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", motKhatuDt = ");
        sb.append(motKhatuDt);
        sb.append(", motKeihouCd = ");
        sb.append(motKeihouCd);
        sb.append(", motKeihouNm = ");
        sb.append(motKeihouNm);
        sb.append(", motKeihousbtCd = ");
        sb.append(motKeihousbtCd);
        sb.append(", motKeihousbtNm = ");
        sb.append(motKeihousbtNm);
        sb.append(", motKeihodtSbt = ");
        sb.append(motKeihodtSbt);
        sb.append(", motKeihoSibtCd = ");
        sb.append(motKeihoSibtCd);
        sb.append(", motTaioubunruiCd = ");
        sb.append(motTaioubunruiCd);
        sb.append(", motTaioubunruiNm = ");
        sb.append(motTaioubunruiNm);
        sb.append(", motKyoyuFlgNm = ");
        sb.append(motKyoyuFlgNm);
        sb.append(", motKeisokutansisbtCd = ");
        sb.append(motKeisokutansisbtCd);
        sb.append(", motSetteisbt1Nm = ");
        sb.append(motSetteisbt1Nm);
        sb.append(", motSetteisbt2Nm = ");
        sb.append(motSetteisbt2Nm);
        sb.append(", motSettei1 = ");
        sb.append(motSettei1);
        sb.append(", motSettei2 = ");
        sb.append(motSettei2);
        sb.append(", motKeisokutaniCd = ");
        sb.append(motKeisokutaniCd);
        sb.append(", motKeisokutaniNm = ");
        sb.append(motKeisokutaniNm);
        sb.append(", motKyokusei = ");
        sb.append(motKyokusei);
        sb.append(", motKeisokuErrCd = ");
        sb.append(motKeisokuErrCd);
        sb.append(", motKeisokuErrNm = ");
        sb.append(motKeisokuErrNm);
        //v2_2-28 追加開始
        sb.append(", motSetteiJyotaiSbtCd = ");
        sb.append(motSetteiJyotaiSbtCd);
        sb.append(", motSetteiJyotaiSbtNm = ");
        sb.append(motSetteiJyotaiSbtNm);
        //v2_2-28 追加終了
        sb.append(", sakKhatuDt = ");
        sb.append(sakKhatuDt);
        sb.append(", sakKeihouCd = ");
        sb.append(sakKeihouCd);
        sb.append(", sakKeihouNm = ");
        sb.append(sakKeihouNm);
        sb.append(", sakKeihousbtCd = ");
        sb.append(sakKeihousbtCd);
        sb.append(", sakKeihousbtNm = ");
        sb.append(sakKeihousbtNm);
        sb.append(", sakKeihodtSbt = ");
        sb.append(sakKeihodtSbt);
        sb.append(", sakKeihoSibtCd = ");
        sb.append(sakKeihoSibtCd);
        sb.append(", sakTaioubunruiCd = ");
        sb.append(sakTaioubunruiCd);
        sb.append(", sakTaioubunruiNm = ");
        sb.append(sakTaioubunruiNm);
        sb.append(", sakKyoyuFlgNm = ");
        sb.append(sakKyoyuFlgNm);
        sb.append(", sakKeisokutansisbtCd = ");
        sb.append(sakKeisokutansisbtCd);
        sb.append(", sakSetteisbt1Nm = ");
        sb.append(sakSetteisbt1Nm);
        sb.append(", sakSetteisbt2Nm = ");
        sb.append(sakSetteisbt2Nm);
        sb.append(", sakSettei1 = ");
        sb.append(sakSettei1);
        sb.append(", sakSettei2 = ");
        sb.append(sakSettei2);
        sb.append(", sakKeisokutaniCd = ");
        sb.append(sakKeisokutaniCd);
        sb.append(", sakKeisokutaniNm = ");
        sb.append(sakKeisokutaniNm);
        sb.append(", sakKyokusei = ");
        sb.append(sakKyokusei);
        sb.append(", sakKeisokuErrCd = ");
        sb.append(sakKeisokuErrCd);
        sb.append(", sakKeisokuErrNm = ");
        sb.append(sakKeisokuErrNm);
        //v2_2-28 追加開始
        sb.append(", sakSetteiJyotaiSbtCd = ");
        sb.append(sakSetteiJyotaiSbtCd);
        sb.append(", sakSetteiJyotaiSbtNm = ");
        sb.append(sakSetteiJyotaiSbtNm);
        //v2_2-28 追加終了
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: AlarmSnapInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
