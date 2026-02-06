package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設定値状態識別CD情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/23 v2_2-28 新規
 *            2007/3/30 CW22-0201 SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/23 山田 直樹 初版
 * @author 2007/3/30 山田 直樹 CW22-0201 SIバグ修正
 * @see IBusinessObject
 */
public final class ResultSetupStatSbtCdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResultSetupStatSbtCdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定値状態識別CDです。
     */
    private int setupStatSbtCd = NullValueConstants.INT_NULL;
    
    //CW22-0201 SI追加開始
    /**
     * 警報計測値履歴IDです。
     */
    private long keisokuRid = NullValueConstants.LONG_NULL;
    //CW22-0201 SI追加終了

    /**
     * <p>[概 要] 設定値状態識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値状態識別CD
     */
    public int getSetupStatSbtCd() {
        return setupStatSbtCd;
    }

    /**
     * <p>[概 要] 設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetupStatSbtCd 設定値状態識別CD
     */
    public void setSetupStatSbtCd(int newSetupStatSbtCd) {
        setupStatSbtCd = newSetupStatSbtCd;
    }
    
    //CW22-0201 SI追加開始
    /**
     * <p>[概 要] 警報計測値履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値履歴ID
     */
    public long getKeisokuRid() {
        return keisokuRid;
    }

    /**
     * <p>[概 要] 警報計測値履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuRid 警報計測値履歴ID
     */
    public void setKeisokuRid(long newKeisokuRid) {
        keisokuRid = newKeisokuRid;
    }
    //CW22-0201 SI追加終了
	
    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        //CW22-0201 SI追加開始
        sb.append("keisokuRid = ");
        sb.append(keisokuRid);
        //CW22-0201 SI追加終了
        sb.append("setupStatSbtCd = ");
        sb.append(setupStatSbtCd);

        return new String(sb);
    }

}

/*
 * $Log: ResultSetupStatSbtCdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/01/23 09:47:38  n-yamada
 * UT Complete
 *
 */