package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.io.Serializable;


/**
 * <p>[概 要] 装置情報を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IEquipInfo extends Serializable {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEquipInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 簡易REを表す階層区分です。
     */
    int CLASS_TYPE_RE = 0;

    /**
     * センタ接続装置を表す階層区分です。
     */
    int CLASS_TYPE_CENTER_DIV = 1;

    /**
     * 情報転送装置を表す階層区分です。
     */
    int CLASS_TYPE_INFO_DIV = 2;

    /**
     * 情報転送装置ユニットを表す階層区分です。
     */
    int CLASS_TYPE_UNIT_DIV = 3;

    /**
     * 監視装置を表す階層区分です。
     */
    int CLASS_TYPE_MONITOR_DIV = 4;

    /**
     * <p>[概 要] 装置IDを返します。</p>
     * <p>[詳 細] 装置 ID は下記の項目を返します。
     * <ul>
     * <li>エンティティ「センタ接続装置」カラム「センタ接続装置ＩＤ」<li>
     * <li>エンティティ「情報転送装置」カラム「情報転送装置ＩＤ」<li>
     * <li>エンティティ「情報転送装置ユニット」カラム「情報転送装置ユニットＩＤ」<li>
     * <li>エンティティ「監視装置」カラム「監視装置ＩＤ」<li>
     * <li>エンティティ「簡易ＲＥ」カラム「簡易ＲＥＩＤ」<li>
     * </ul>
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    String getDivId();
}

/*
 * $Log: IEquipInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */